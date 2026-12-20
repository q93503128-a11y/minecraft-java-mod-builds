# 기생술사 침투 저항·생체 수복 판정 검수 (2026-12-20)

기준 78db88895e791636d159bc4482cf22d594c5364e. 이전 전직 효과 수정의 [자동 빌드](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/50579008941) SUCCESS.

정본 classes/PARASITE_SKILL_TREE.md, classes/PARASITE_ACTIVES.md 및 FINAL_AUDIT_WIRING_MATRIX_2026-12-03.md와 생산 코드 비교. 침투 정밀화, 저항, BD/종 숙련, 숙주 HP/피해/이동, 생존 전이, 수복, 인간 의태는 기존 랭크 수치 경로를 유지한다.

- 생체 수복: 기존 SavedData는 실제 host.heal 전에 예정량을 차감했다. 취소/감소/반올림된 회복과 실제 건강 변화를 대조하지 않았다. 회복 callback의 실제 HP 증가만 남은 예산에서 차감, 기존 5초 기한 및 쿨다운 유지. 외부 모드가 회복을 증폭하는 동작 자체를 강제로 덮어쓰지 않는다.
- 침투 저항: Pre에서 피해 배율만 적용하고 진행도 손실/약한 피격 보호 소비를 실제 Post 피해로 이동. 기존 시야/BD/소유권 조건, 손실 수치 및 15랭크 조건 보존.
- 수복 피격 중단: 실제 Post 피해로 옮겨 후속 방어/흡수로 적용되지 않은 피해가 중단을 일으키지 않도록 한다. 전투 잠금은 기존 공통 CombatTracker.onDamage Post를 사용한다. 생체 수복/침투의 피해 임계값 자체 변경 없음.
- ParasiteFoundationVerifier에 회복 취소, 부분 적용, 기한 유지, 쿨다운 미환급 회귀 추가. 실제 NeoForge 타 모드 이벤트 상호작용·숙주 조종/계승 전체는 런타임 미검증.
- 스킬 후보(조직 강화 저HP 넉백, 고유 공격 후 평타, 인간 의태 배출 후 기동 등)는 여전히 제안/실전 미확정. 이번 수정에 포함하지 않음. 다른 직업 검수 완료 주장 없음.
- 새 CI 미확인. CLIENT/PLAYTEST/MULTIPLAYER NOT TESTED.
