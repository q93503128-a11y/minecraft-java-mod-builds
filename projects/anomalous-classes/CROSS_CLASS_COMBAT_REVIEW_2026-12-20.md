# 교차 직업 전투 판정 검수 (2026-12-20)
기준 ffdde2a51341c53fef67285a857fa8084303785f; 이전 기생술사 판정 수정 [50579768336](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/50579768336) SUCCESS.
정본 FINAL_AUDIT_WIRING_MATRIX_2026-12-03.md, CLASS_SWITCH_ORIGINAL_STATE_POLICY_V2.md, ALLY_RELATIONS.md, classes/PUPPET_MILESTONES.md, classes/PACT_SKILL_TREE.md, classes/SWARM_SKILL_TREE.md, classes/BARRIER_SKILL_TREE.md.

## 코드에서 확인 및 수정
- 군체 역할 갱신은 월드 시간 10틱 간격인데 개체 age %10/20/30 조건을 다시 사용하여 생성 위상에 따라 추적·평타·재결집 반격이 계속 누락될 수 있었다. 추적은 기존 10틱 갱신마다, 공격은 같은 월드 시간 기준 20/10/30틱 간격으로 실행. 기존 공격 계수·군체 수·재생·쿨다운 변경 없음. 급습 실패 시 성공 메시지 방지. stale proxy 공격 차단(희생의 기존 동일 호출 내 secondary 피해는 살아 있는 현재 proxy를 사용).
- 계약 이사엘/벨칸이 같은 target UUID의 recentExtras를 공유하여 이사엘이 먼저 작동하면 벨칸의 별개 패시브가 억제되었다. 효과+대상별 cooldown 분리; 기존 60/80/100/120틱 유지. 무장 직조의 보너스는 Pre, 소모는 적법한 양의 Post 피해에서 처리. 0 피해 Post의 기본 1위계 보상도 방지.
- 인형 반응 동조 25: 다른 인형의 명중 보너스가 Pre에서 소모되던 경로를 실제 양의 Post로 이동. 전직 성공 시 활성 협공만 제거하고 내부 쿨 유지. 방패 보호는 실제 살아 있는 현재 등록/소유/활성 직업 인형 및 같은 차원 소유자만 허용하며 아군 공격으로 보호 연계 생성 방지.
- 공통 권위: 오래된 군체 proxy, 소유자가 불일치하는 인형, 현재 직업/생존/접속 조건이 맞지 않는 ACTIVE 지배 및 기생 점유 실체의 가해를 차단. 기존 팀/PvP 및 지배체 피해 허용 예외 유지.
- 결계술사는 압축/방호/순간 방벽/술식탄 경로를 검토했으나 이번 배치에서 판정 변경 없음. 투사체 실제 경계 통과 궤적, 복수 결계 선택, 실제 보호 API 우선순위는 추가 런타임 검증 필요.

## 검증
SwarmRulesVerifier: 모든 20개 생성 위상에서 60틱 내 기본 3/연계 6/재결집 2회 pulse.
PactPassiveRulesVerifier: 서로 다른 계약의 같은 대상 cooldown 독립 및 만료 경계.
Pre/Post 판정 및 소유권/AI는 코드 검토, 실제 이벤트 재현은 미수행. 신규 CI 미확인. CLIENT/PLAYTEST/MULTIPLAYER NOT TESTED.
미확정 돌파 효과, 48개 계약 패시브 전체, 모든 외부 모드 특수 피해, 저장 파일 간 강제 종료 원자성까지 검증했다고 주장하지 않음. UI/아트/기존 스킬 수치 변경 없음.
