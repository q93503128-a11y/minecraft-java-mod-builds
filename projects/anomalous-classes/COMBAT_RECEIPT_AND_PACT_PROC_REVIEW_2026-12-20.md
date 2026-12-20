# 실제 피해 기록·계약 연쇄 판정 검수 (2026-12-20)
기준 7869faf959f732a4673f29d447e9421f6cef0677. 직전 교차 직업 수정 [50590418353](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/50590418353) SUCCESS.
근거 classes/PACT_16_COMBAT_DESIGN_BASELINE_V3.md, classes/BARRIER_CASTER.md, classes/SWARM_SKILL_TREE.md.

- 계약 고유 패시브가 만드는 MAGIC 피해도 기존 2/4위계 일반 공격 Post에 재진입하여 하스텔 상환·네레아/비아르 회복을 발동할 수 있었다. 기존 1~4위계 flat 및 patron-scaled 수동 추가타를 동기적인 source/victim identity로 표시하고 공격형 Post 재진입을 제외한다. 직접 평타/권능 및 피격자 방어/반격, 공통 XP는 기존 경로 유지. 임의의 외부 마법 피해를 모두 제외하지 않는다.
- 비아르 생명의 역류: 요청 회복량이 아니라 실제 HP 증가량으로 5초 예산 및 심화 증거 기록. 외부 모드의 회복 증폭 강제 제한은 별도 호환 검증 사항.
- CombatHitReceipt는 특정 hurt 호출 중 해당 target/source의 LivingDamageEvent.Post 양의 피해 추적. 취소/완전 흡수/무관한 중첩 피해는 성공으로 보지 않는다. 계약 추가타, 군체 급습·소모 주타격, 결계 술식탄/압축 적중 및 첫 보상에 사용. 계약 직접 권능의 기존 시전 성공/쿨다운 판단은 이번 변경에서 유지.
- 결계 보호 대상은 공통 소유권 해석기를 사용해 자신과 실제 팀원의 인형/지배체/숙주/군체/길들인 생물까지 포함. 주민 보호 유지, 아군/자기 개체의 공격은 결계 내구를 소모하지 않는다. 기존 공격자-피격자 선분 판정은 유지: 실제 투사체 비행 경로 추적 미구현.
- IntegratedCoreVerifier에 중첩 호출/다른 source/0 피해/예외 종료 회귀 추가. 실제 NeoForge 이벤트에서 source identity가 일치하는지, 공격 반사로 군체 소모 도중 개체가 사망하는 경우, 타 모드 및 멀티는 실게임 검증 필요.
- 신규 CI 결과 미확인. CLIENT/PLAYTEST/MULTIPLAYER NOT TESTED. 승인 기획 수치 및 UI/디자인 변경 없음.
