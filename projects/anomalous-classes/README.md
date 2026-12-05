> **2026-11-25 계약술사 강행 파기·위약금·칠익의 금기 자동 검증 완료:** 정식 해약은 기존 2단계 승인/원자 제물 소비 보존, 강행 파기는 기존 해약 위약금·하스텔 기존 채무를 그대로 미납 NBT 기록 후 종료, /pact redeem으로 원자 정산·재계약 허용. 무고한 주민/비적대 골렘 실사망 금기를 이사엘·칠익에 적용·UUID 중복차단. [Actions #45539903734](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/45539903734) **BUILD VERIFIED / JAR PRODUCED**, 16계약 위약금·세이브·격리 검사 PASS; 실제 클라이언트/멀티 미테스트. 개별 금기/면책 확정 안 된 다른 계약을 임의로 창작하지 않음. [구현 기록](./PACT_FORCE_RELEASE_AND_COVENANTS_CHECKPOINT_2026-11-25.md). **다음 채팅은 [6직업 전수 감사 인계서](./NEXT_CHAT_HANDOFF_6CLASS_AUDIT_2026-11-25.md)부터.**

> **2026-11-25 군체술사 전술 관리 구현:** 기존 이름 기반 전술 8개 저장을 고유 UUID·수정 버전·순서 기반 데이터로 확장, 구형 저장 불러오기 시 기존 활성 이름과 비율 유지. 공통 **U 관리 화면**, 군체술사 전용 **G 빠른 전술 화면**(기존 G 키 직업별 분기), 저장·이름 수정·삭제·순서 변경·일시 비율 적용/복원·즉시 선택을 기존 `MenuUi` 시각 자산으로 연결. [CI #45537546610](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/45537546610) **BUILD VERIFIED / JAR PRODUCED**, `verifySwarmRules` 회귀 검증 성공. 현재 퀵 화면은 기존 `Screen` 기반이므로 **게임 내 이동을 계속 유지하는 논블로킹 휠은 미구현**, 실제 시각·동작 평가와 Codex 마감이 필요. [전술 구현 체크포인트](./SWARM_TACTICS_IMPLEMENTATION_CHECKPOINT_2026-11-25.md).

> **2026-11-25 군체술사 스킬트리 9종·5등급 군체 핵 서버 효과 연결:** 기존 그래프 스킬트리 주요 단계의 대응 랭크를 사용해 공격·급습·희생·갑피·탄도 대응·호위·자연 증식·재결집·추적을 서버 계산에 반영. 실제 장착한 군체 핵 등급만 공격·개체 내구에 +5/+10/+15/+20/+40% 적용. 실제 피격의 잔여 피해를 NBT로 보존하고 군체 역할 변경 시 남아 있는 부상도 처리. [Actions #45535522465](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/45535522465) **BUILD VERIFIED / JAR PRODUCED**, `verifySwarmRules`와 기존 그래프 트리 검증 통과. **실게임·멀티플레이 NOT TESTED.** [성장 효과 체크포인트](./SWARM_GROWTH_FOCUS_IMPLEMENTATION_CHECKPOINT_2026-11-25.md).

> **2026-11-22 군체술사 비행 서버 구현:** 운반군 물리 예약(역할별 N 합 보존)·비행 자격·H 전환·바닐라 이동/충돌·운반군 피격 및 부족 시 감속 착륙·전직/차원/재접속 정리. [GitHub Actions #45018666549](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/45018666549) **BUILD VERIFIED / JAR PRODUCED**, 군체 규칙 검증 통과. **CLIENT PLAYTEST / MULTIPLAYER NOT TESTED**, 전술 GUI/매개체·패시브 고유 효과/정식 디자인 **NOT IMPLEMENTED**. [비행 구현 체크포인트](./SWARM_FLIGHT_IMPLEMENTATION_CHECKPOINT_2026-11-22.md).

> **2026-11-22 군체술사 2차 원격 표적·급습·소모 서버 연계:** R 무료 서버 시선 표적·Z 실제 접근 후 급습·X 실제 공격대 일부 희생, 사거리·아군·서버 쿨다운과 세이브/직업 변경 연계. [GitHub Actions #45006788611](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/45006788611)에서 **BUILD VERIFIED / JAR PRODUCED**, `verifySwarmRules` (N 보존·자유 전술·희생·쿨다운) 통과. 1차 실피격·클라이언트·멀티플레이 **NOT PLAYTESTED**, 비행·전술 GUI·고유 패시브 효과·Codex 시각 디자인 **NOT IMPLEMENTED**. [이번 체크포인트](./SWARM_COMBAT_IMPLEMENTATION_CHECKPOINT_2026-11-22.md).

> **2026-11-22 4위계 성취형 심화 개발:** 나하르(기록한 흑성 공격→강적 격파), 라키엘(실제 피해 후 서약검→강적 격파), 오르마스(피해를 흡수한 대륙의 피부→분쇄→강적 격파), 비아르(뿌리 후 유효 회복→서로 다른 3생물군계)를 1·2차 고유 성장 시련에 연결. [구현·검증 경계](./PACT_TIER4_EARNED_DEEPENING_CHECKPOINT_2026-11-22.md). 심화에 초희귀 최초 계약 제물 반복 강제 없음, 기존 1~3위계 및 16제단·채무·계약 체결 규칙 보존. **[최종 Actions #44970995262](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44970995262) BUILD VERIFIED / JAR PRODUCED**. 16종 전부 심화 서버 코드·전용 검사 통과, 실게임·멀티·시각 디자인은 미검증., Minecraft 실전·멀티·시각 디자인은 미검증.

> **2026-11-22 군체술사 첫 전투·실피격 서버 수직 슬라이스:** 3역할 충돌체와 유효 군체 수량·재증식, 기본 생존 반격, 사용자 이름·비율 지정 전술, 좀비/스켈레톤 AI 타깃 연계, 아군 피해 필터 및 직업 XP 귀속 구현. **Actions [#44992232163](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44992232163) BUILD VERIFIED / JAR PRODUCED**. 실제 피격/화살·클라이언트·멀티플레이 **NOT TESTED**, 급습/소모/비행/정식 Codex 시각·GUI **NOT IMPLEMENTED**. [군체 구현 체크포인트](./SWARM_IMPLEMENTATION_CHECKPOINT_2026-11-22.md).

> **2026-11-20 3위계 4종 심화 통합:** 칠익의 재판관(선고→판결), 메르자드(화염 표식→왕의 화염), 타론(석갑→분쇄/석갑 파괴 반격), 아르켄(실제 공격 관측→기록 재현) 고유 전투 성취를 두 차례 심화·개별 증명/서버 저장·재료 확인 및 최종 승인에 연결. 1·2위계 기존 심화/16제단/수호자 입문 시련과 다중 가호 규칙 보존. [개발 체크포인트](./PACT_TIER3_DEEPENING_IMPLEMENTATION_CHECKPOINT_2026-11-20.md). **[Actions #44689561180](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44689561180)에서 BUILD VERIFIED / JAR PRODUCED**. Minecraft 실전/멀티/최종 아트 미검증.

> **2026-11-20 네르아 성역 금기·회복 / 계약 조항 조회:** 네르아 제단 핵 직접 파괴(생존/계약 보유) 때만 친화 1회 감소·서버 저장, 실제 수중 해류→압력 연계로 서로 다른 적을 타격해 원상 복구. 모든 계약 조항을 제물 소모 없이 /pact terms <id>로 재확인 가능. 일반 채굴/낚시/항해, 다른 제단/미계약자/크리에이티브에는 금기 제재 없음. [검증 경계 및 구현 기록](./PACT_NEREA_SANCTUM_AND_TERMS_CHECKPOINT_2026-11-20.md). 네르아 서버 로직은 1차 빌드에서 통과했고, 16종 계약 조항·관계명 한·영 전수 확인과 치명타 회복 증명까지 반영한 **[Actions #44673677553](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44673677553)에서 BUILD VERIFIED / JAR PRODUCED** (32,255,965바이트). 실제 클라이언트·멀티플레이·최종 시각 디자인은 미검증.

> **2026-11-20 계약 금기·회복 기능 묶음:** 이사엘×벨칸 충돌 1회 기록 및 재접속 후 유지, 정식 해약 후 실제 주민 방어 3건을 통한 신앙 회복, 구형 저장 호환·신앙 복제 방지, 하스텔 잔액의 선택적 금괴 정산(/pact settle → /pact confirm)을 구현했다. 16종 공통 금기 면책이나 강행 파기를 완성했다는 뜻은 아니다. [현재 갈등·복구 체크포인트](./PACT_CONFLICT_AND_RESTITUTION_CHECKPOINT_2026-11-20.md). [Actions #44671383373](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44671383373)에서 **BUILD VERIFIED / JAR PRODUCED**를 확인했고, 실제 게임·멀티플레이는 미실행.

> **2026-11-20 2위계 심화 구현:** 카르다(폭풍 도약→강타), 네르아(해류→압력), 셰로(관측→응징), 하스텔(실제 채무 완납) 각각에 1·2차 선택형 심화를 추가했다. 별개 서버 증명·제물·재확인·한글 설명과 종별 심화 효과·회귀 검증기를 연결했다. [구현 체크포인트](./PACT_TIER2_DEEPENING_IMPLEMENTATION_CHECKPOINT_2026-11-20.md). **[Actions #44660488870](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44660488870) BUILD VERIFIED / JAR PRODUCED**이며 실제 Minecraft·멀티플레이 테스트는 미실행.

> **2026-11-20 1위계 계약 심화 서버 작업:** 이사엘·벨칸·우르겐·리드나에 각기 다른 실제 권능 행동 증명, 두 차례 선택적 심화, 계약별 서버 저장 진행도·일반 재료 봉납·최종 승인·가호/기술 강화·관계 상승 경로를 연결했다. 2~4위계 개별 심화·현현과 전 존재 금기는 미확정 기획을 임의 확정하지 않고 남겨뒀다. [심화 개발 체크포인트](./PACT_TIER1_DEEPENING_IMPLEMENTATION_CHECKPOINT_2026-11-20.md). [Actions #44644586601](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44644586601)에서 **BUILD VERIFIED / JAR PRODUCED**. 실게임·멀티 테스트는 미실행.

> **2026-11-20 최신 개발 상태 — 제단 16종 데이터·월드젠 통합:** 1위계 이사엘·벨칸·우르겐·리드나의 제단과 공용 탐험 상자, 16종 공유 40청크 생성 후보, 육상 40:30:20:10 시험 비율·해양 네르아 전용 선택, 1위계 제단 계약서 조회를 추가. 1~4위계 16계약자의 전투 기능 코드는 2026-11-18 빌드/JAR 검증을 통과했으며, **이번 월드젠 통합 변경도 [Actions #44639840274](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44639840274)에서 BUILD VERIFIED / JAR PRODUCED**한다. 최종 모델·대형 제단 건축·월드 시드·클라이언트·멀티플레이 테스트는 미실행. [제단 월드젠 최신 구현](./PACT_16_ALTAR_WORLDGEN_CHECKPOINT_2026-11-20.md).

> **아래 2026-11-18 단계별 잠금/미구현 설명은 과거 체크포인트다.** 현재 활성 계약 수와 기능 상태는 최신 `PROJECT.md`, 코드 및 위 체크포인트를 우선한다.

> **2026-11-18 3위계 서버 구현 체크포인트:** 칠익의 재판관·메르자드·타론·아르켄의 계약 제물·서버 시련 증명·고유 권능/기본 패시브와 공용 제단 월드젠을 추가했다. 1~3위계 **12명은 구현된 계약 수직 구간**, 4위계 4명은 잠금. [3위계 개발 현황](./PACT_TIER3_IMPLEMENTATION_CHECKPOINT_2026-11-18.md). 시련 수호자·제단은 기능용 구조물 단계이므로 최종 모델·규모·VFX는 뒤의 Codex 단계. 플레이테스트·멀티 미실행.

> **2026-11-18 계약술사 2위계 서버 진행:** 카르다·네르아·셰로·하스텔의 실제 계약 제물/해약/서버 권능 및 월드에서 생성되는 각 제단의 기능성 핵·공용 보물상자 코드를 추가. **3·4위계는 잠금 유지**, 제단 외형·클라이언트/멀티플레이 검수는 미실행. [2위계 서버 코드 체크포인트](./PACT_TIER2_IMPLEMENTATION_CHECKPOINT_2026-11-18.md). 6직업 코드 완성 후 통합 플레이테스트, 이후 Codex 디자인 순서 유지.

> 2026-11-18: 계약술사 1위계 4종의 서약·제물·가호·실전 권능 서버 기반을 구현 중. 계약/해약은 두 단계로 확정하며, 현재 고위 12종은 제단·권능 미구현이므로 선택 불가. 상세 내용: [계약술사 1위계 개발 현황](./PACT_TIER1_IMPLEMENTATION_CHECKPOINT_2026-11-18.md). 6직업 구현 후 통합 플레이테스트와 Codex 시각 작업 순서 유지.

> **2026-11-18:** 결계술사 서버 전투 기능(독립 방어/압축/격리, 보조 주문, 직업/쿨타임/중복 방지)과 정신·인형·결계 직업 자동 HP 성장 1차 구현. [현황/남은 작업](./BARRIER_GAMEPLAY_IMPLEMENTATION_CHECKPOINT_2026-11-18.md). 투명 결계 시각 프리뷰·VFX와 사용자 플레이테스트는 **아직 진행하지 않음**. 6직업 구현 이후 통합 테스트와 Codex 시각 작업 진행.

# 이능 직업 서바이벌

Minecraft Java 1.21.1 / NeoForge 21.1.244 모드. 6직업 선택·변경, M 키 프로필, 서버 저장 성장과 대형 스킬트리 UI를 포함한다.

## 조작

- 처음 월드에 들어오면 직업을 고른다. 최초 선택 중에는 화면을 닫을 수 없다.
- `M` 키로 프로필을, `J` 키로 스킬트리를, `U` 키로 직업 관리를 연다. 각 키는 Minecraft 설정에서 변경할 수 있다. 직업 관리 화면은 프로필·스킬트리·직업 변경 및 매개체 화면으로 연결된다.
- `/class` 명령도 기존대로 사용할 수 있다.
- 좌우 방향키, 화면 화살표, 직업 아이콘, 마우스 휠로 둘러본다.
- 변경은 최근 플레이어가 피해를 주거나 받은 뒤 8초 동안 잠긴다. 이 시간은 D11에서 테스트 후보로 둔 기본값이다.
- 직업마다 레벨·XP·SP·영구 데이터 칸을 따로 저장한다. 바닐라 경험치와 인벤토리는 건드리지 않는다.

## 프로필·스킬 트리

- 프로필은 저장된 직업 레벨·경험치·SP와 서버 플레이어의 현재 바닐라 능력치(최대 체력, 공격력, 이동 속도, 방어력)를 보여준다.
- 프로필에서 `스킬 트리`와 `직업 관리`로 이동한다. 직업 관리의 `매개체` 화면에는 현재 직업의 실제 3×3 제작법을 표시하고, 보유한 매개체를 서버 저장 전용 슬롯에 장착·해제할 수 있다.
- 스킬 트리는 직업별 대형 분기 지도다. 드래그로 이동하고 휠로 확대·축소하며, 노드에 마우스를 올리면 이름·효과·비용·경로 조건을 확인한다.
- 6직업 지도에는 581개 구매 노드가 있으며 각 트리의 전체 가격은 900SP다. 주요 노드는 기존 패시브의 랭크 구간을 기록하고, 소형 노드는 최대 체력·방어력·이동 속도·공격력을 실제 플레이어 속성에 반영한다.
- 노드 구매·경로 조건·SP 차감·무료 전체 초기화는 서버가 결정한다. 초기화는 비전투 중에만 가능하며, 직업별 투자 상태를 따로 저장한다.
- 기존 랭크 데이터는 완성된 구간을 새 노드로 옮기고, 미완성 구간에 쓴 SP를 반환한다. 이관은 6직업 상태를 검증한 다음 한 번만 저장하며, 경험치·레벨·영구 데이터는 유지한다.
- 기존 주요 패시브의 기본/랭크 효과는 최신 서버 코드에 연결되어 있다. 세부 돌파 후보 및 모든 효과의 실전 동작은 아직 검증되지 않았다. [직업별 연결 감사](./FINAL_AUDIT_WIRING_MATRIX_2026-12-03.md)를 기준으로 구현과 미검증 상태를 구분한다.
- RPG XP는 바닐라 경험치와 분리된다. 적 처치(소유한 지배체·인형·숙주 포함), 광석/원목 채집, 최초 제작품, 첫 생물군계·차원 발견, 발전 과제, 직업별 새로운 소유 성취로 획득한다. 동일 위치 단기 반복 채굴과 최초 보상 재수령만 제한한다.
- P30 XP 곡선은 약 30시간 Lv300 목표의 **시험값**이며, 활동별 지급량은 플레이타임을 실제 측정해 조정해야 한다. 레벨업마다 3SP 지급, Lv301에서 누적 900SP. 일반 레벨업은 서버에서 저장하며, `/class test grant-levels <amount>`는 관리자 테스트 전용으로 유지한다.

## 현재 구현 경계

직업별 전투 능력·성장 이벤트·매개체 효과·관리 데이터와 동작은 서버 코드에 연결되어 있다. 세부 미구현 후보와 실게임 검증 경계는 최신 [프로젝트 상태](./PROJECT.md) 및 [통합 감사](./FINAL_AUDIT_WIRING_MATRIX_2026-12-03.md)를 따른다. 실제 클라이언트·플레이·멀티플레이는 미검증이다. 직업별 영구 상태는 오버월드의 `SavedData`에 UUID별로 저장한다.

## 직업 매개체

- 직업 관리 화면에서 현재 직업의 5등급 매개체 제작법을 3×3으로 확인할 수 있다. 6직업 30개 제작법은 화면과 서버가 같은 정본 데이터를 사용한다.
- 현재 직업 매개체를 보유 중이면 전용 슬롯에 서버 권위로 장착·해제할 수 있으며, 슬롯은 재접속 후에도 저장된다. 실제 장착 매개체의 직업별 효과는 서버 계산에 연결되어 있으며 실게임 검증은 남아 있다.
- 1등급 매개체는 각 직업 제작법으로 만들며, 2~5등급은 중앙 칸에 직전 등급 매개체를 넣어 승급한다. 계약술사 불가해 등급은 불사의 토템 또는 바다의 심장을 받는다.

## 직업 선택 UI 검토

- [정적 레이아웃 검토 및 기준 이미지 비교](ui/reviews/2026-11-08/STATIC_LAYOUT_REVIEW.md)
- [16:9 GUI Scale 2 정적 미리보기](ui/reviews/2026-11-08/class-selection-static-16x9-scale2.png)
- [16:9 GUI Scale 4 영어 정적 미리보기](ui/reviews/2026-11-08/class-selection-static-16x9-scale4-en.png)
- [4:3 GUI Scale 4 영어 정적 미리보기](ui/reviews/2026-11-08/class-selection-static-4x3-scale4-en.png)
- [리소스 출처와 보존된 이전 아트](THIRD_PARTY_ASSETS.md)

2026-11-08 후속에서 Minecraft 1.21.1 `Screen.render()`의 배경 호출을 확인해 UI 블러 중복을 제거했다. 레이아웃 검사는 소스 좌표 계산과 정적 이미지에 기반하며, Minecraft 클라이언트의 실제 글꼴 렌더링·클릭 동작은 클라이언트 테스트로 표시하지 않는다.

## 대형 스킬트리

- 6직업별 배경과 고유 패시브 아이콘을 분리된 PNG 리소스로 적용했다. 12장 승인 시안은 스타일 기준으로 사용하고, 전체 화면 PNG를 붙이지 않았다.
- [대형 그래프 정적 검토와 이관 검증](ui/reviews/2026-11-10/SKILLTREE_GRAPH_STATIC_REVIEW.md)
- 배경·아이콘 생성 원천과 사용 조건은 [THIRD_PARTY_ASSETS.md](THIRD_PARTY_ASSETS.md)에 기록했다.

## 공통 메뉴 프레임

- [프로필·스킬트리 패널 프레임 잔상 및 모서리 원인 분석, RGBA 감사, 전후 합성 검토](ui/reviews/2026-11-11/FRAME_ROOT_CAUSE_REVIEW.md)
- 이 정적 검토 이미지는 실제 Minecraft GPU 출력이 아니다. 클라이언트 화면 최종 확인은 사용자가 진행한다.

## 개발

Java 21과 Gradle Wrapper를 사용한다.

```powershell
./gradlew.bat clean build
./gradlew.bat runClient
```

산출물은 `build/libs/anomalous-classes-0.1.0-alpha.1.jar`에 생성된다. 저장소의 `artifacts/`에 추적된 기존 JAR은 2026-11-14의 역사적 산출물로 최신 코드와 다르다. 최신 소스에서 성공한 [Build anomalous-classes CI](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/workflows/build-anomalous-classes.yml)의 deliverables를 사용한다.
