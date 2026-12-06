# 인형술사 전직 회수 일괄 검증 (2026-12-06)

기준: 6dc46d40b87beff4162108bc7606c27c04f2deec. 승인 정본 CLASS_SWITCH_ORIGINAL_STATE_POLICY_V2.md.
- 이전 제작법 후속 CI: [build 47520385326](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47520385326), [external pack 47520385324](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47520385324), 모두 SUCCESS.
- 기존 전직은 빈 칸 수 확인 후 개별 ledger recall/discard/add를 반복했다. 후속 항목이 거절되면 앞선 전환을 취소하지 못하는 구조였다. 실제 정상 플레이에서 데이터 손실을 재현한 것은 아니다.
- 모든 인형의 상태/ID/소유권/revision/구성/생존 조건 및 빈 슬롯을 먼저 확인하고 아이템 생성까지 준비한다. 단일 서버 스레드에서 모든 ledger 변경을 검증 후 일괄 적용하고 예약 슬롯에 직접 넣는다. 기존 HP, 공격 회복 시각, 구성과 원가, 소유권을 보존한다. stale revision/중복 ID/누락/타 소유 요청은 ledger와 hold를 변경하지 않는다.
- IntegratedCoreVerifier에 두 인형 batch, 실패 전후 NBT 일치, 성공 후 reload, 이전 revision 재전개 및 replay 거절 검사를 추가했다.
- 기존 저장 키·스키마, 직업 변경 조건, 인벤토리 용량, 밸런스 변경 없음. 타 직업, UI, 아트 수정 없음.
- 한 서버 스레드 내 검증 실패의 부분 적용을 예방한다. SavedData/플레이어 인벤토리/청크 파일 사이의 강제 종료 원자성을 증명하거나 해결한 것은 아니다. 별도의 저장 순서·복구 계약과 실제 crash/restart 시험이 남아 있다.
- 새 CI 결과 확인 전 BUILD/TESTED는 미확인. CLIENT/PLAYTEST/MULTIPLAYER NOT TESTED.
