# 이능 직업 서바이벌 — Codex 독립 검수 인계
## 사용자 최신 결정
통합 자동·서버 검증 및 JAR → 남은 핵심 작업 → Codex 독립 검수/수정 → 정식 디자인 → 사용자 실플레이. 이전의 디자인 전 사용자 플레이 게이트는 이 결정으로 대체한다. 자동 검증 통과가 플레이 검증 통과를 의미하지 않는다.
## 검증 기준
- repo q93503128-a11y/minecraft-java-mod-builds, main, projects/anomalous-classes/. Minecraft 1.21.1, NeoForge 21.1.244, Java21.
- 게임 코드 기준 449ac49a57cfe14c983ec8d166167575cbb0e186; 이후 문서 변경과 실제 코드 변경을 구분하고 최신 main 다시 확인.
- CI https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47062997969 SUCCESS, JAR verify PASS 32411155 bytes / 285 classes.
- JAR+SHA256 https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47062997969/artifacts/15698126214 (expires 2026-12-17 UTC).
- 외부 모드 13 JAR 동시 부팅 및 20/20 외부 숙주 클래스 확인의 역사적 기준은 11-16 #43741441267; 최신 코드로 재실행 필요. 수동 dispatch 도구 미지원으로 이번 세션 실행 못 함.
## 독립 검수 범위
AGENTS.md, docs/BUILD_STANDARD.md, docs/QUALITY_STANDARD.md, PROJECT.md, PLANNING_DECISION_REGISTER_V1.md, D11, 직업별 정본, INTEGRATED_CORE_AUDIT_2026-12-03.md, MANAGEMENT_SERVER_INTEGRATION_2026-12-03.md와 실제 소스/리소스/테스트를 비교. 과거 완료 주장 자체를 증거로 사용 금지.
- 6직업 각 핵심 전투/성장/57 패시브와 돌파/30 매개체/관리/전직/저장, 581 구매 노드/각 900SP/3SP per level. 보류 2직업 활성화 금지.
- 특히 정신 협공 실제 Post 및 보너스 소비, 잔류/포획, 인형 방향 차단/실제 투사체 및 진형, 기생 안전 이탈/원본 숙주 AI와 계승, 결계 배치/격리, 계약 16종 권능/심화/채무/PvP 및 미확정 금기, 군체 실체/역할/재생/비행/G 퀵 UX.
- 공통 서버 이벤트 순서, PvP/team/소유권/CC/지연 피해, 전직 실패 원자성, XP 설치 블록 이동 및 폭발, 구조물 탐험/협동 XP, 장비 죽음 위치, 저장 재접속/차원, 멀티 네트워크 리비전/악성 요청, 관리 화면 실제 데이터/로컬라이제이션/키 충돌.
- 명확한 결함은 기존 기획과 규칙을 유지하고 수정. 미확정 수치/효과는 임의 확정 금지. 기존 테스트 삭제/no-op 금지. 현재 30h 성장 밸런스는 실측 전 시험값.
- 최신 외부 모드 서버 검증 workflow validate-anomalous-classes-external-pack.yml 실행 또는 동등한 로컬 공식 pinned pack 부팅. 실제 이벤트 테스트 가능한 환경에서 재현. 사용자 실플레이는 디자인 후로 보류.
- 실제 검증 결과를 CODE REVIEWED / AUTOMATED TESTED / BUILD VERIFIED / JAR PRODUCED / SERVER BOOT / CLIENT / MULTIPLAYER로 구분. 정적 검증으로 플레이 성공 주장 금지.
- 검수 수정 후 빌드 1회 의미 있는 단위로 실행. 이후 정식 디자인: 기존 UI 프레임/시안과 참조, 전용 모델·텍스처·애니메이션·VFX·사운드 및 실제 판정 일치. 서버 규칙 임의 재설계 금지. UI 입력/상태 기능 확인 및 화면 검수는 사용자 플레이 요구와 별개.
