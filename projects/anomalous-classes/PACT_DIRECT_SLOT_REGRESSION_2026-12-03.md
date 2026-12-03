# 계약 권능 단축키 최종 감사 수정
기준 6517d7d의 자동 스트레스 100000/10000/100 및 외부 서버 boot 검증 모두 성공. D09 보충의 첫 3계약 Z/X, C/V, B/G와 첫 권능 하나인 경우 빈칸 규칙에 실제 compact list가 어긋남.
- 서버 SavedData에 고정 slot index→patron:ability 저장. 1~3번째 계약은 빈 pair, 추가 계약은 실제 빈칸에 제안/추가하고 기존 키를 덮어쓰지 않음. 해약/강행 파기는 해당 권능만 삭제. 빈 키는 아무 기술도 시전하지 않음.
- 구형 저장에 없는 slot map은 기존 계약 순서에서 정본 pair 배치로 1회 이관. 기존 계약/제물/심화/채무/쿨다운 변경 없음.
- 기존 R 페이지는 점유 페이지 기준(해약 후 6개 이하 권능이 여러 페이지에 흩어져 있어도 접근할 수 있도록 빈 페이지 건너뜀). 사용자 맞춤 재배치는 Codex UI/서버 계약의 별도 개선; 자동 배치가 사용자 지정으로 가장하지 않음. NBT malformed/unknown/duplicate slot sanitize.
- spectator/dead 상태 변조 C2S 요청은 서버 진입에서 차단. /pact 거래·권능도 spectator 제외. 단순 조회 요청은 보존.
- 실제 catalog/SaveData에서 빈 키, 추가, release, NBT, legacy 및 전체 enabled 권능 보존 회귀 검사 추가. 해당 CI 결과 별도.
