# 최종 통합 감사 — Codex 검수 이전

## 최종 통합 감사 결과 (2026-12-03)
- 최신 소스 기준 `973c6229616e7ae1422dc45349a6adcc36ab30b4`; 직전 `0402831`과 production Java/resources 동일, 변경은 IntegratedCoreVerifier의 NBT Tag import만.
- [전체 자동 검사](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47073382111): SUCCESS; build/libs/anomalous-classes-0.1.0-alpha.1.jar (32432169 bytes, 292 classes). [JAR/SHA-256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47073382111/artifacts/15703105986) (artifact expires 2026-12-17T09:11:39Z).
- [외부 통합 실제 전용 서버](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47073099622) SUCCESS at production SHA 0402831; 13 JAR, 256 registered external EntityTypes, 20/20 pinned hosts verified, 정상 부팅/종료. [서버 로그/manifest](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47073099622/artifacts/15703345267).
- 기준 6517d7d에서 29 verify tasks 및 100000 level/allocation, 10000 deterministic swarm lifecycle and XP shares, 100 NBT reloads, 30 focus combos PASS. 0402831에서 신규 슬롯 검증기 Tag import 오류; production build/서버는 통과. 최신 973c622 결과 위 참조.
- [57 패시브/23 권능/30 매개체 실제 연결 감사](./FINAL_AUDIT_WIRING_MATRIX_2026-12-03.md), [교차 시스템 감사](./FINAL_INTEGRATION_AUDIT_2026-12-03.md), [계약 입력 회귀](./PACT_DIRECT_SLOT_REGRESSION_2026-12-03.md).
- 사용자 최신 게이트: Codex 독립 검수·수정 → 정식 디자인 → 사용자 실플레이. CLIENT/MULTIPLAYER/실제 전투 동작 전체 NOT TESTED; 자동/서버 부팅과 구분. 세부 후보 돌파·외부 AI/보호 adapter와 crash atomicity는 명시된 잔여 검수. 기존 기획 및 확정 규칙 보존.

기준 3ca0be7 (CI #47071207775 성공), 직전 0e2901c 외부 서버 #47067351943 성공(13 JAR, 256 external entities, 20/20 profiles). 198 Java / 146 Markdown 인벤토리 확인; 이번 감사는 핵심 경로·데이터·실제 자동 fixture 중심이며 파일 344개 전체 줄별 독립 검증 완료라는 주장 아님.

## 독립 재계산
| 직업 | 패시브 | 랭크 합 | 구매 노드 | SP |
|---|---:|---:|---:|---:|
| 정신 |10|270|94|900|
| 인형 |10|290|101|900|
| 기생 |10|285|108|900|
| 결계 |9|300|102|900|
| 계약 |9|270|86|900|
| 군체 |9|270|90|900|
합계 57 패시브, 1685 랭크, 581 구매 노드, 5400 SP. legacy rank_cost 합과 실제 layout node 합 독립 일치; 30개 제작식 unique/3×3/직전 동일직업 재료 1개 확인. XP P30 Lv25=5649, Lv100=72277, Lv200=300288, Lv300=713125/897 SP, Lv301=718264/900 SP, Lv500=2176609/1497 SP, Lv1000=10280877/2997 SP. Lv300 군체 112 N/44 nominal DPS, 기생 host level-only HP×1.3588/Damage×1.598, 정신 base9/인형 base4. 사용자 실제 30h/실전 DPS는 미검증.
## 수동 코드 결함 및 변경
- ClassSelection/SkillTree/legacy Focus mutation dead/spectator 거절. 기존 noncombat reset/전직/revision 보호 유지.
- 계약 권능 페이지 축소 후 UI 표시와 실제 키 페이지 일치.
- 기생 자발적 이탈: 실제 안전 공간 외 두 높이의 block clip/로드 경로 검사. 완전 swept AABB는 아니며 좁은 코너/외부 collision은 실게임 확인 필요.
- 군체: 실제 LivingDamageEvent.Post 적용값을 hurt의 호출별 capture에 전달해 논리 N 차감, 차단/감소된 피해를 원래 raw 수치로 계산하지 않음. 사망 proxy 재생성/부활 시 regen pause/temporary 정리.
- 회수된 인형/비활성 군체의 지연 공격 차단; 실제 소유/registry revision 검사. projectile owner 추적 가능한 경우만. 외부 지연 효과 전부를 증명하지 않음.
- IntegratedCoreVerifier 생산 로직 deterministic 100000레벨/분배 경계, 10000 N 상태전이/XP 분배, 100 NBT round trips, 6개 full graph 및 30 focus 조합 추가. 실제 실행 결과 별도.
- 외부 통합 워크플로는 본 프로젝트 Java/resources/build 변경도 감지하도록 path scope 확장(이 checkpoint co-load 보장, 향후 잦은 수정 시 기준에 따라 CI 정책 재검토).
## Codex 독립 검수에서 반드시 재현할 잔여 사항
- 57 passive base/rank wiring/수치와 30 focus 수식 확인. 모든 후보 돌파 구현 보장 아님: 정신 잔류/충격 연계, 인형 자세/진형/접힘, 기생 원본 AI/계승, 계약 미확정 금기/현현, 군체 G wheel UI. 기존 기획에서 미승인 수치를 임의 확정하지 말 것.
- 전직: 정상 loaded/unloaded 원상복귀, inventory full/호스트 탈출 불가/레지스트리 불일치에 대한 refusal, 복수 파일 크래시 원자성. 실제 월드 이벤트 테스트 필요.
- PvP: 16 owner truth table는 실제 2클라이언트 아님. 외부 보호 API/CC/지연 효과/원본 몹 공격/AI 복원 실제 재현.
- XP: 협동 타격 분배, 설치 이력 피스톤/폭발/구조물 loaded reference, 사망 이벤트 취소 순서 실제 서버 테스트. 구조물 450XP와 협동 조건은 기존 시험 후보/기술 결정. 외부 모드 블록 이동은 미지원.
- 리소스/화면: existing UI slot46+network protocol4, 관리 상태/직업 변경/모든 실제 버튼/키. 3D barrier preview와 고품질 모델/animation/VFX/audio/G nonblocking wheel는 디자인 단계.
- 전체 완료=CODE REVIEWED+자동 fixture와 실제 build/server boot 구분. 사용자 직접 실플레이는 Codex 검수·디자인 후. 현재 client/multiplayer NOT TESTED.

최종 실제 서버 checkpoint 완료 후 외부 pack workflow path 확장은 원래 modpack/workflow 범위로 복구(향후 사소한 변경에 13 JAR 서버 검증 자동 반복 방지); [skip ci] 문서/trigger-only, 검증된 production sources 변경 없음.
