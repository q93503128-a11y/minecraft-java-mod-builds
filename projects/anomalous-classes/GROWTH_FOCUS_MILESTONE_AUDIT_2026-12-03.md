# 6직업 성장·매개체·돌파 감사 — 2026-12-03

기준 main 3ed7f1fdb26741e2de2557a5aeeded00209c944f. 해당 Build anomalous-classes #46886574596 성공 직접 확인.
이 문서는 6직업 성장 축/매개체/일부 주요 돌파의 소스 감사다. 전수 플레이 검수나 전체 기획 완료가 아니다.

## 1. 확정 정책
- D11: 직업별 무제한 RPG 레벨, 레벨당 3SP, 900SP 유한 그래프, 비전투 무료 초기화. Lv300 종결급 목표, 별도 재화/환생 없음.
- TIER5_FOCUS_MULTIPLAYER_ECONOMY_AND_POWER_REVISION_V1: 정신력+100/유지-40/침투+28%; 나머지 5직업 핵심 스탯+40%, 인형 슬롯+5. 실제 효과 영역만 적용.
- COMBAT_POWER_CALCULATION_AND_LEVEL_SCALING_V1: 제안 성장식은 dry-run baseline이며 사용자 수치 확정 아님. 기존 보스 패턴 존중, 직업 일괄 수치 평준화 금지.

## 2. 자동 성장 대조 (Lv300, 랭크0/장비 없음)
| 직업 | 현재 Java | 기획 대비 |
|---|---|---|
| 정신 | LevelHealthGrowth .12/레벨, MentalDominatorConfig 정신100+5x, 회복2.5+.06x, 장악1+.035x, 슬롯 성장 | 본체55.88HP, 정신1595, 회복20.44/s. 실제 지배 전력·원본 몹 호환 미검증 |
| 인형 | LevelHealthGrowth .06/레벨, PuppeteerRules.stats .025/.030 sqrt 성장, maxActive 1+floor(sqrt(x/24)) | 본체37.94HP, 인형 HP×1.408/공격×1.490, 기본4기. 부품별 실전·AI 미검증 |
| 기생 | ParasiteRules.healthMultiplier/damageMultiplier는 BD·숙련·패시브·매개체만; humanMaximum 8+.08r | RPG L 자동 숙주 성장 및 인간형 소폭 성장 누락. 기존 시험안 숙주 HP×(1+.0012x), 공격×(1+.002x), 인간형8+.04x+.08r. 수치 확정 아님 |
| 결계 | LevelHealthGrowth .045/레벨, BarrierRules.power 1+.025(sqrt(L)-1) | 본체33.455HP, 위력×1.408, 중형 압축 원시 합36.608HP. 강화 후보 ×3.95는 미승인; 적용하지 않음 |
| 계약 | LevelHealthGrowth 기본0, PactCombatService.power/activePower에 직업 레벨 없음 | 본체20HP+가호/그래프, 권능 자체 레벨 강화 누락. 기존 시험안 PactPower=1+.005x+.020(sqrt(L)-1), HP20+.08x. 자동 추가타, 고정 방호 상한도 검토. 회복률/제물/채무/쿨 제외 |
| 군체 | SwarmRules.maximum 16/48/80/128(L1/25/100/500), Lv300=104, 이후 128 고정; 일반 공격 12 상한, 급습34/소모60, 내구 L1000 상한 | 본체 레벨 HP 없음, 장기 핵심 성장 포화. 기존 상한은 verifier가 의도적 제한으로 검사하므로 제거 대신 논리 N·실제 성능/오버플로 함께 설계. Lv300=112 비교안과 현재 104 차이 명시 |

모든 본체 수치에 그래프 minor 스탯/원본 장비/가호는 제외. LevelHealthGrowth의 +500 방어적 상한도 존재. Lv300 종결급 체감은 산술로 인증 불가.

## 3. 30개 매개체
- data/focus_recipes.json: 30 entries, 30 unique class/tier, 메아리 조각/네더의 별 0, 최고 계약 증표 토템 또는 바다의 심장. 생성기/UI catalog/기존 verify_focus_recipes.py의 30종 패턴·전단계 소모·리소스 일치 검사 존재.
- ClassFocusItems: 6 class × 5 FocusTier, stack size 1. 실제 인벤토리 slot 46, profile-backed ClassFocusEquipmentContainer, 동일 UUID 한 슬롯. 이전 management action은 별도 호환 경로.
- 실제 효과: MentalDominatorRules 15/25/40/60/100%, 유지4/10/17/25/40%, 침투0/4/8/13/28%; PuppeteerRules 인형 공격/HP 5/10/15/20/40, 전개1~5; ParasiteRules 숙주 HP/공격 5/10/15/20/40; BarrierRules 결계/순간벽 내구·압축 5/10/15/20/40; PactBlessingService 가호와 PactCombatService 일반 권능 5/10/15/20/40; SwarmGrowthRules 공격/내구 5/10/15/20/40(패시브와 기존 가산 방식 유지).
- 결함: ClassFocusEquipmentContainer.change는 저장 dirty만 호출하고 계약 가호 갱신 누락. 기존 ClassFocusService에는 apply 있음. 실제 슬롯 경로에도 동일 apply 추가.
- 결함: 계약 넉백 저항 가호에는 focus 계수 누락. 다른 가호와 동일 1회 적용.
- 결함: 이사엘 Ward가 activePower/power 비율로 계산되어 매개체 계수가 상쇄되고 피해 경감률 자체가 증폭. 시전 시 고정 10HP 상한에 activePower 한 번 적용, 기존 경감률 유지하도록 수정. 방호의 새 성장식 수치는 아직 미적용.
- 인형은 현재 초과 시 신규 전개 금지(PuppetService.deploy); 기획도 안전 회수 방식 미정. 기존 인형 삭제 금지. 숙주 HP는 100틱, 인형 HP는 40틱 갱신; 즉시성 추가 검수. 기존 결계는 시전 스냅샷을 유지하는 계약이므로 소급 회복 금지.

## 4. 패시브 돌파 검수 경계
- 정신: 다중 결속 슬롯, 정신 과부하/봉쇄/충격 수치 경로 존재. MILESTONE_DESIGN의 별도 피격/AI/초기 침투 돌파 상세는 전수 대조 미완료.
- 인형: 여분의 실 전개, module_adaptation >=20 투사 명중, 방패 10/30, response_attunement >=10 등의 행동 경로 존재. 모든 PUPPET_MILESTONES 후보가 구현됐다는 의미 아님.
- 기생: 침투 저항 수치·실제 피해 경로, 생존 전이 10/20/30 충전 존재. 5/15/25 저항의 별도 진행 보존·넉백 후보, 수복 방해 완화 등 개별 돌파 미확인.
- 결계: 다중 전개 15/35의 실제 4/5기 검증기, 기타 수치 노드 연결. 시전 시간 후보는 D09 즉시 설치 우선으로 보류.
- 계약: 9개 랭크 연결, 무장 직조/이중 조율 시간 시험값. 별도 넉백 복귀, 현현/금기/4위계 쿨 분류 등 남음.
- 군체: 호위10 재배치, 급습20 이동 보너스, 희생30 연계 존재. 탄도 15 후보 대신 현재 rank>0 반응, 재결집20의 별도 돌파 없음(연속 보정은 존재). 정확한 후보 조건의 승인/검증 필요.
- 현재 그래프 minor는 일반 스탯, major는 이전 랭크 구간. 581 purchase nodes/6×900SP 기존 검사 유지. 후보 돌파 미구현을 일괄 사용자 승인 누락으로 판정하지 않음.

## 5. 다음 작업
1. 기존 문서의 기생/계약 레벨 시험식 연결을 의미 있는 작업 단위로 실시하고 수치 후보임을 명확히 유지. 군체 장기 포화와 본체 레벨 성장 검토; 결계 ×3.95 자동 확정 금지.
2. 6직업별 돌파 전수 대응표 및 관리 데이터/UI 동작·공통 XP/전직/저장/PvP 확인.
3. 사용자 통합 플레이테스트 전 개별 JAR 플레이 요구 금지. Codex 디자인은 이후.

이번 commit: 명백한 매개체/방호 결함 수정 및 수식 회귀 fixture 추가. 새 CI 결과는 별도 확인. 실제 CLIENT PLAYTEST / MULTIPLAYER NOT TESTED.
