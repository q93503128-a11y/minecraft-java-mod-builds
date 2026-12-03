# Build and Runtime Report

## 최종 통합 감사 결과 (2026-12-03)
- 최신 소스 기준 `973c6229616e7ae1422dc45349a6adcc36ab30b4`; 직전 `0402831`과 production Java/resources 동일, 변경은 IntegratedCoreVerifier의 NBT Tag import만.
- [전체 자동 검사](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47073382111): SUCCESS; build/libs/anomalous-classes-0.1.0-alpha.1.jar (32432169 bytes, 292 classes). [JAR/SHA-256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47073382111/artifacts/15703105986) (artifact expires 2026-12-17T09:11:39Z).
- [외부 통합 실제 전용 서버](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47073099622) SUCCESS at production SHA 0402831; 13 JAR, 256 registered external EntityTypes, 20/20 pinned hosts verified, 정상 부팅/종료. [서버 로그/manifest](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47073099622/artifacts/15703345267).
- 기준 6517d7d에서 29 verify tasks 및 100000 level/allocation, 10000 deterministic swarm lifecycle and XP shares, 100 NBT reloads, 30 focus combos PASS. 0402831에서 신규 슬롯 검증기 Tag import 오류; production build/서버는 통과. 최신 973c622 결과 위 참조.
- [57 패시브/23 권능/30 매개체 실제 연결 감사](./FINAL_AUDIT_WIRING_MATRIX_2026-12-03.md), [교차 시스템 감사](./FINAL_INTEGRATION_AUDIT_2026-12-03.md), [계약 입력 회귀](./PACT_DIRECT_SLOT_REGRESSION_2026-12-03.md).
- 사용자 최신 게이트: Codex 독립 검수·수정 → 정식 디자인 → 사용자 실플레이. CLIENT/MULTIPLAYER/실제 전투 동작 전체 NOT TESTED; 자동/서버 부팅과 구분. 세부 후보 돌파·외부 AI/보호 adapter와 crash atomicity는 명시된 잔여 검수. 기존 기획 및 확정 규칙 보존.


> **2026-12-03 최신 사용자 결정 (이전 작업 순서보다 우선):** 통합 자동/서버 검증 및 JAR → 잔여 핵심 구현 정리 → Codex 독립 코드 검수 및 수정 → Codex 정식 디자인 → 사용자 통합 실플레이. 디자인 전 사용자 플레이 요구 금지. 자동 테스트와 실플레이 판정 분리. [최신 인계](./CODEX_INDEPENDENT_REVIEW_HANDOFF_2026-12-03.md).

## 2026-12-03 — 6직업 통합 자동 검증 기준 JAR

- 코드 SHA: 449ac49a57cfe14c983ec8d166167575cbb0e186.
- [CI #47062997969](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47062997969) SUCCESS. 37 Gradle tasks, 36 executed, one up-to-date; all verification tasks completed. IntegratedCoreVerifier: six-class independent growth, ownership/cooldown NBT, 16 relationship cases, placed XP blocks and six management codecs PASS.
- JAR VERIFY PASS: 32,411,155 bytes / 285 classes. [JAR + SHA256 + logs](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/47062997969/artifacts/15698126214). Artifact archive digest sha256:b17ec9699a38e3d8dbc00ed7342b0e240914943622048e9f071ff6171231f4d2 (not the individual JAR hash). Artifact expires 2026-12-17 UTC.
- BUILD VERIFIED / JAR PRODUCED / AUTOMATED FIXTURES PASS. Latest external co-load, client gameplay, actual multiplayer NOT TESTED. The separate unrelated cd-a15-export workflow failed; not a failure of the anomalous-classes build. No claim of complete gameplay.


## 2026-11-22 — 제4위계 나하르·라키엘·오르마스·비아르 성취형 심화

- **검증된 코드 SHA:** [`278a5ad`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/278a5ad9875c3957e749b9246f099e96eb2eeb1d). 각 4위계 계약자의 1차 실제 권능 연계·2차 실제 강적 처치/세 생물군계 뿌리+회복 성취. 서버 이벤트에서 유효 적대 대상·실제 막타의 출처를 확인, 비아르 바이옴 NBT는 구형 월드에 추가 가능. 최초 계약의 초희귀 소재를 심화 때 반복 요구하지 않고 서버 동의/제물 비용·심화 진행도 별도 유지.
- **관계 회귀 방지:** 1~4위계 모두 2차 심화를 끝낸 뒤에도 합법적인 기술 행동으로 해당 계약 관계를 개선할 수 있으며, 완료된 심화 증명·제물은 반복 수령할 수 없다. `acceptsEvent`에 대한 신규 전수 단계 회귀를 포함.
- **BUILD VERIFIED / JAR PRODUCED:** [GitHub Actions #44970995262](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44970995262) **SUCCESS**. Java21 `clean build`, Gradle checks, 기존 16종 계약·제단·1/2/3위계 심화·금기/채무 검증 PASS, 신규 `verifyPactTierFourDeepening` PASS, JAR 구조·SHA-256·artifacts 업로드 완료.
- **신규 검증 출력:** `Four earned fourth-tier quests, strong-hostile conquest phases, distinct-biome NBT, legacy stages, payments, multi-bond isolation and no replay: PASS`.
- **JAR:** `build/libs/anomalous-classes-0.1.0-alpha.1.jar`, **32,265,696 bytes, 241 classes**. [JAR 및 SHA-256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44970995262/artifacts/14733995836) · [전체 빌드 로그](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44970995262/artifacts/14733303620).
- **현재 완료/미완료 구분:** CODE REVIEWED / BUILD VERIFIED / JAR PRODUCED. 실제 Minecraft **CLIENT / PLAYTESTED / MULTIPLAYER: NOT TESTED**. 서버 이벤트의 실전 순서, 강적 HP 기준 70·2마리, 비아르 3바이옴, 1/1.08/1.20 보상은 **시험/조정 수치**. 아트·3D/애니메이션/VFX/사운드·최종 계약 GUI·4위계 특별 현현/나머지 금기 면책은 별도.
- **정본:** [4위계 성취형 심화 체크포인트](./PACT_TIER4_EARNED_DEEPENING_CHECKPOINT_2026-11-22.md). 게임 코드 SHA 이후 [skip ci] 문서 전용 변경.

---

## 2026-11-20 — 계약술사 3위계 4종 실제 전투 성취 심화

- **검증 코드:** [`00960d0`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/00960d0cfa55f8346b5bf449ea6aeeddd3182071). 칠익의 재판관·메르자드·타론·아르켄의 기존 대표 권능 실제 명중/방호/관측 상태에서 2회 선택적 심화 가능. 3위계 가호 및 공격 권능에 1.00/1.08/1.18 증가분, 별개 전투 동작(표식 판결 후 수호·화염 연쇄·석갑 파괴 뒤 분쇄·서로 다른 공격 유형 재현). 최초 고유 수호자 시련/3위계 제단 체결 조건은 그대로.
- **증명/제물/저장:** 각 심화 1차 3회, 2차 5회(시험값), 명시적 재료·위약금/최종 승인 전 필수 성취. NBT에서 계약별 진행도·영구 입문 시련 기록 분리, 재접속·체결 반복/해약 뒤 회복되지 않은 비용·다른 계약 진행도 혼합을 회귀 확인. 아르켄의 입문 메아리 조각과 4위계 초희귀 소재 반복 강제 없음.
- **BUILD VERIFIED / JAR PRODUCED:** [GitHub Actions #44689561180](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44689561180) **SUCCESS**. Java21 full Gradle clean build, 신규 `verifyPactTierThreeDeepening`, 기존 전체 16계약·16제단·1/2위계 심화·이사엘/네르아 갈등/저장 테스트, jar 구조 및 SHA-256, 업로드 모두 PASS.
- **신규 회귀 로그:** `Four tier-three earned rites, no repeated rare relics, separate guardian proof, NBT upgrades, multi-bond isolation and no replay: PASS`. 기존 1·2위계 심화, 16종 계약/제단 및 금기 회귀 PASS.
- **출력:** `build/libs/anomalous-classes-0.1.0-alpha.1.jar` **32,258,806 bytes / 241 classes**. [JAR + SHA256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44689561180/artifacts/14608271228), [전체 빌드 로그](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44689561180/artifacts/14608405659).
- **검증 경계:** Minecraft CLIENT / REAL-WORLD PLAYTEST / MULTIPLAYER / GUI-VFX-SOUND ART / 실제 보스 및 체감 밸런스 **NOT TESTED**. 4위계 심화·현현은 **NOT IMPLEMENTED**. 빌드 PASS로 실전 완성 판정 불가.
- **정본:** [3위계 심화 개발 및 검증 체크포인트](./PACT_TIER3_DEEPENING_IMPLEMENTATION_CHECKPOINT_2026-11-20.md). 성공한 코드 SHA 뒤는 [skip ci] 문서 수정만 수행.

---


## 2026-11-20 — 네르아 심해 성역 위반·회복 및 16계약 조항 조회

- **검증된 코드 기준:** `26149ee25086a4799c4b4fc708ae135c97653a10`. PactCovenantService의 실제 네르아 제단 핵 파괴 이벤트→1회 친화 감소 및 Bond NBT, 실전 수중 해류→압력 연계로 서로 다른 적 2명에게 명중→정확히 잃은 친화만 복구. 일반 채광·낚시/항해/크리에이티브와 다른 제단·계약자 무제재.
- **서버 안전성:** 같은 적 반복 사용·재접속 복제·저친화 무한 보상·기존 계약 상태 변조 방지, 옛 월드 NBT 필드 기본값 호환. 정상 마지막 일격으로 적이 죽어도 사전 검증한 타깃 UUID를 사용하므로 성취 누락 방지.
- **읽기 전용 계약서:** `/pact terms <id>`에서 현재 관계·위약금·해당 금기를 계약 상태 변화/무료 취소/재료 지급 없이 조회. 16종 관계명/조항 한·영 번역 누락 방지 검증기 추가. 상위 위계의 관계명은 기존 기획 후보이며 상위 전투 관계·금기 전면 구현이 아니다.
- **빌드:** [GitHub Actions #44673677553](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44673677553) **SUCCESS**. Java 21 Gradle clean build, 신규 `verifyPactNereaSanctum`, 기존 16제단·16계약·이사엘 갈등·1·2위계 심화·NBT 회귀, JAR/sha256 아티팩트 모두 통과.
- **검사 출력:** `Sixteen localized covenant terms, Nerea unique hostile water rites, single sanctuary breach, exact affinity restitution, persistent proof and legacy migration: PASS`.
- **검증된 JAR:** `build/libs/anomalous-classes-0.1.0-alpha.1.jar` (**32,255,965 bytes / 241 classes**). [산출물·SHA-256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44673677553/artifacts/14600859407), [전체 CI 로그](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44673677553/artifacts/14600414918).
- **한계:** 검증기는 데이터·저장 및 로컬라이제이션·구현의 정합성을 확인한다. 실제 Minecraft 클라이언트 제단 파괴/주문 타격·보스·모드 상호작용, 월드/멀티 및 UI/애니메이션/VFX는 **NOT TESTED**. 다른 미확정 금기/면책/강행 파기, 3·4위계 개별 심화·현현은 **NOT IMPLEMENTED**. 정확한 친화 감소/회복 횟수는 플레이테스트 전 시험값.
- **정본:** [네르아 성역·계약서 체크포인트](./PACT_NEREA_SANCTUM_AND_TERMS_CHECKPOINT_2026-11-20.md). 빌드 성공 이후 [skip ci] 문서 변경만 수행.

---

## 2026-11-20 — 이사엘·벨칸 금기 갈등 영속화와 복구, 하스텔 선택형 채무 결산

- **검증 게임 코드:** [`da147d1`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/da147d1ff863e1bfe075899fc8b13584c3d17bac). 이사엘–벨칸 양쪽 서명 시 1회 -10(실제 현재 신앙 한도) 충돌 저장, 벨칸 해약 뒤 실제 서로 다른 적대자로부터 주민 3회 방어해 원상 복구, 기존 NBT 마이그레이션 시 추가 감점 금지. 정상 주민 보호의 같은 적 반복/재시작 +1 재파밍 제한.
- **하스텔:** 기존 전투 채무 상환 경로 유지. 선택형 `/pact settle` → `/pact confirm`으로 실채무당 금괴 1개를 **자발적 일회성** 납부. 기존 위약금과 별개, 계약·심화/기타 채무 상태에는 영향 없음.
- **BUILD VERIFIED / JAR PRODUCED:** [GitHub Actions #44671383373](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44671383373) **SUCCESS**. Java21 clean build, 기존 계약 16종·제단·1/2위계 심화 회귀, 신규 PactCovenantConflictVerifier, Jar 구조·SHA-256·artifact 모두 PASS.
- **신규 검증 로그:** `One-time celestial breach, no upkeep, unique-threat restoration, legacy no-double-charge, multiplayer separation, debt persistence: PASS`. 여기서 “separation”은 여러 **UUID의 데이터 레코드 격리** 검증이며 실제 멀티플레이 검증은 아니다. 저신앙 갈등에서 +10 자유 복구 방지, 구형 저장 중복 제재 방지, 특정 적 반복 방호로 신앙 파밍 방지.
- **산출물:** `build/libs/anomalous-classes-0.1.0-alpha.1.jar`, 32,252,054바이트 / 240 classes. [JAR + SHA-256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44671383373/artifacts/14600461949), [전체 실행 로그](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44671383373/artifacts/14600856407).
- **미검증/미구현:** 실제 클라이언트의 물리 방호·시점·피격 타이밍, 제물 납부·중복 네트워크 패킷, 실제 Minecraft 멀티플레이, 디자인/애니메이션/VFX, 16종 전체의 금기·면책/강행 파기·특별 현현 및 3·4위계 세부 심화는 아직 NOT TESTED/NOT IMPLEMENTED. 단순 빌드 성공으로 게임 완성 간주하지 않음.
- **정본:** [갈등과 회복 체크포인트](./PACT_CONFLICT_AND_RESTITUTION_CHECKPOINT_2026-11-20.md). 검증된 실행 코드 이후의 [skip ci] 커밋은 문서 전용.

---


## 2026-11-20 — 계약술사 2위계 4종 심화·관계·채무 연계

- **코드 대상 SHA:** [e2508cd](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/e2508cdb2dcdd11e576dfa428a347c8e78d8f1b7). 카르다/네르아/셰로/하스텔 각자의 실제 사용 권능 증명, 2단계 심화 제물/서버 최종 확인, 단계별 가호·고유 전투 효과. 기존 하스텔 채무는 면제하지 않으며 연계 완납 사건으로만 증명.
- **BUILD VERIFIED / JAR PRODUCED:** [Actions #44660488870](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44660488870) SUCCESS. Java21 clean build, 기존 16제단·1~4위계 계약·1위계 심화 회귀, 새 `verifyPactTierTwoDeepening` PASS, JAR 구조/SHA-256 및 업로드 통과.
- **검증기 로그:** `Tier-two distinct rites, canon thresholds, multi-bond debt, NBT roundtrip, proof cap and paid stage transitions: PASS`. 기존 1위계 심화·계약·제단 검증기도 PASS.
- **JAR:** build/libs/anomalous-classes-0.1.0-alpha.1.jar (32,247,944바이트, 240 classes). [JAR+SHA-256 artifact](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44660488870/artifacts/14595416893) / [raw logs](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44660488870/artifacts/14595955869).
- **검증 한계:** 실제 Minecraft PvE 콤보 타이밍·AI 상태·스테이지 보상 체감·클라이언트/멀티플레이·모델/VFX는 NOT TESTED. 3·4위계 개별 심화, 특별 현현, 금기 충돌 면책과 강행 파기 종합 시스템 미완. 사용자 원래 방향 6직업 핵심 코드→통합 게임 검수→Codex 시각 작업 유지.
- **상세 기록:** [2위계 심화 구현 체크포인트](./PACT_TIER2_DEEPENING_IMPLEMENTATION_CHECKPOINT_2026-11-20.md). 빌드 대상 코드 SHA 이후 [skip ci] 문서 커밋만 추가.

---

## 2026-11-20 — 1위계 4종 계약 심화·계약 관계 전투 증명

- **검증 코드 기준:** [3b6d1f1](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/3b6d1f1523152c9b9d3625046a9b1203cc28c0a0). 이사엘·벨칸·우르겐·리드나 각각의 실제 전투 권능 증명→진행도 저장→2단계 명시적 봉납·확정, 계약별 관계 및 강화 가호·기술을 추가. 2~4위계의 구체 심화·현현은 미구현.
- **BUILD VERIFIED / JAR PRODUCED:** [Build anomalous-classes #44644586601](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44644586601) **SUCCESS**. Java 21 clean build, 기존 16제단·모든 위계 계약 검사, 신규 `verifyPactTierOneDeepening`, Jar 구조 검사 및 SHA-256 생성·아티팩트 업로드 PASS.
- **검사 로그:** `Four earned first-tier rites, separate evidence, staged costs, NBT and no free replay: PASS`. 미승인 고위계 심화 비활성, 서명 없는 증명 거부, 다른 계약에 진행도 복제 불가, 1차/2차 증명·NBT 지속성·부당 임계값 거부·해약 후 재계약 상태 확인.
- **산출물:** `build/libs/anomalous-classes-0.1.0-alpha.1.jar`, 32,245,097 bytes / 240 classes. [JAR+SHA 아티팩트](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44644586601/artifacts/14588525487), [전체 로그](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44644586601/artifacts/14587724178).
- **검증 경계:** 진행도·계약 갱신의 단위 검증은 통과했으나 실제 Minecraft 클라이언트/월드/보호 행동·전투 기술 손맛/인벤토리 최종 지불·서버 멀티테스트는 **NOT TESTED**. 고위계 퀘스트별 구체 조건 및 정식 UI·모델/현현은 이번 성공 범위 밖. 6직업 기능→실게임 검토→Codex 디자인 순서 유지.
- **정본:** [계약술사 1위계 심화 체크포인트](./PACT_TIER1_DEEPENING_IMPLEMENTATION_CHECKPOINT_2026-11-20.md). 빌드 성공 이후 문서 정리만 `[skip ci]` 처리했으며 코드는 추가 변경하지 않았다.

---


## 2026-11-20 — 계약술사 전체 16제단 생성 후보 통합

- **기능 코드 HEAD:** [`4b16f7c`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/4b16f7ce91053bd73b69b686e47667e6d7e3c689). 1위계 4종 자연 제단/공용 loot·기존 2~4위계와 40청크 공유 격자 통합, 육상 선택 가중치 40:30:20:10, 해양 네르아 단독, 비해양 유적 액체 검사, 선택적 제단 계약서/명시적 서명.
- **BUILD VERIFIED / JAR PRODUCED:** [GitHub Actions #44639840274](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44639840274) SUCCESS. Java 21 `clean build`, 기존 1~4위계 계약 회귀 검사, 신규 `verifyPactSixteenAltars` PASS, JAR 구조 검증과 해시 생성·아티팩트 업로드 PASS.
- **자동 출력:** `Sixteen shrines, shared loot, ocean-only Nerea, stable block IDs, one placement grid, dry distribution: PASS 1512/1090/732/387`. 이 수치는 61×61 **가상 육상 후보 위치**의 선택 결과이지 실제 시드에서 배치한 건축물 수가 아니다.
- **산출물:** `build/libs/anomalous-classes-0.1.0-alpha.1.jar` (32,232,736 바이트, 236 class). [JAR + SHA-256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44639840274/artifacts/14586785197), [빌드 로그](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44639840274/artifacts/14586345973).
- **검증 한계:** 실제 Minecraft client 런타임, 신규/기존 시드의 지형 생성 성공률, 4k×4k/8k×8k 세계 비교, 구조물 간 충돌, 접근 가능한 상자, 네르아 수중 호흡/출입, 멀티 전리품, 게임 플레이: **NOT TESTED**. 제단은 기능성 블록 건축으로 최종 모델·VFX 완성 아님. 사용자 결정대로 6직업 기능 검토/통합 실게임 테스트 이후 Codex 시각화 단계.
- **상세 체크포인트:** [16제단 월드젠](./PACT_16_ALTAR_WORLDGEN_CHECKPOINT_2026-11-20.md). 이후 `[skip ci]` 문서 커밋은 검증된 실행 코드에 영향을 주지 않는다.

---


## 2026-11-18 — 계약술사 3위계 전투·제단·시련 서버 단계

- **기준 코드 커밋:** [4c9e281](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/4c9e28189c227046a7dd84f4ca254ad9f643d8d6) (3위계 4종·제단·수호자 시련/증명·데이터/회귀 검사) → [b0288e8](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/b0288e848dd3037d1c3db6d702f8f43db97082e9) (2개 Java 타입 오류) → [744eca1](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/744eca1263ded9f86b0e01ae7c8af80ea33f1a82) (3위계 활성 상태를 반영한 검사 기대값, 시련 전 계약서 전체 열람).
- **BUILD VERIFIED / JAR PRODUCED:** [Build anomalous-classes #44260784804](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44260784804) **SUCCESS**, `clean build`, `verifyPactFoundation`, `verifyPactTierTwo`, 신규 `verifyPactTierThree` (시련 완료 중복 방지·NBT roundtrip/2종 공격 기록·서버 권위 자료), 기타 기존 검사, `verify_jar.py` 및 JAR/SHA256 아티팩트 업로드 PASS. [검증된 빌드 JAR 및 SHA256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44260784804/artifacts/14408510404).
- **실패·수정 근거:** [CI #44259927249](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44259927249) Java 컴파일 실패: PactSavedData lambda 변수명이 외부 `id`와 충돌, 틱 int→Long 자동 변환 누락 → 국소 수정. [CI #44260407732](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44260407732) Java 컴파일 통과, 검증기가 3위계도 비활성이라고 판단하던 구형 검사 기대값 실패 → **4위계만 비활성 검사**로 교정. 동일 원인을 무시하거나 CI만 재실행하지 않음.
- **최종 소규모 전투 보완:** 별도 수호자 소환은 일반 자연 스폰의 장비가 자동으로 보장되지 않으므로 칠익 심판자 철도끼/메르자드 돌검/아르켄 쇠뇌를 명시 장착. 이 수십 줄 미만의 후속 개선은 이번 보고 문서와 `[skip ci]`로 묶어 기록하므로 **상기 성공 JAR은 장비 보완 전의 검증 코드**에 해당한다. 추후 4위계 통합 빌드에서 함께 검증.
- **내용:** 계약술사 1~3위계 총 12종 전투/가호 접근, 3위계 4종 전용 제단과 월드젠 공유 격자·공용 상자, 수호자 실전 격파 기반 1회 시련, 계약서/제물 선고지, 시련 증명과 Arken 관측 기록 저장, 멀티 유저 서버 권한 확인. [상세 인계](./PACT_TIER3_IMPLEMENTATION_CHECKPOINT_2026-11-18.md).
- **범위 한계:** 4위계 4종 아직 잠금. 단독 시드 월드젠/서버 런타임/보스 실전/외부모드 전투·멀티플레이는 **NOT TESTED**. 기능성 바닐라 AI 수호자와 소규모 제단 구조물을 고퀄리티 디자인 완성으로 취급하지 않음. 사용자 순서대로 6직업 코드 완성→통합 플레이테스트→Codex 시각 작업.

---


## 2026-11-18 — 계약술사 제2위계 제단·권능 첫 안정 빌드

- **게임 코드:** [b2385f1](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/b2385f121573d3ec2f0b9cd5ce04a59828119f18), **독립 월드젠 간격 검증 수정:** [abf3cba](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/abf3cba44570b28e8d4d0f93cfeb962056473983).
- **BUILD VERIFIED / JAR PRODUCED:** [Build anomalous-classes #44236873523](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44236873523) **SUCCESS**. Java21 `clean build`, 기존 모든 검사, `verifyPactFoundation`, `verifyPactTierTwo`, JAR 검증 및 아티팩트 업로드 통과. [최신 JAR+SHA256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44236873523/artifacts/14397244456).
- **실패 원인과 수정:** 최초 [CI #44236334420](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44236334420)은 **Java 컴파일 및 종전 자동 검사 정상**, 단독 실행 검증기의 Feature 정적 초기화 시 레지스트리가 미부트스트랩되어 `ExceptionInInitializerError` 발생. 월드젠 간격 연산을 `PactAltarPlacement` 순수 함수로 분리, 서버/클라이언트 실행 없이 검증 가능하게 교정 후 동일 대상 재빌드 성공. 컴파일 오류가 아니며 기존 테스트 삭제/무시 없음.
- **내용:** 제2위계 4종 제단 핵·오버월드 신규 청크 월드젠, 일반 상자 전리품, 서버 계약서/제물/해약 두 단계 확인과 사거리·차원 검증, 1/2/4/8 제물 배수·가호 합산, 카르다/네르아/셰로/하스텔 주력 권능 및 핵심 전투 패시브. [상세 인계](./PACT_TIER2_IMPLEMENTATION_CHECKPOINT_2026-11-18.md).
- **현재 잠금:** 제3/4위계 8종 계약 체결·권능 불가. 제단 4종의 실제 시드·지형·기존 구조물 충돌, 해양 접근/호흡 통로, 실전 밸런스는 미검증. 16종 전체 건축 크기/아트는 Codex 단계까지 미완.
- **CLIENT RUNTIME TESTED: NO / PLAYTESTED: NO / MULTIPLAYER TESTED: NO.** 사용자의 6직업 구현 완료 후 통합 실플레이, 그 뒤 Codex 시각 작업 순서를 유지.

---


## 2026-11-18 — 계약술사 1위계 계약·서버 전투 1차

- **코드 기준:** [21152c3](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/21152c38ad46c690531b4104c2d4cf410cb0e7f8). 16종 카탈로그(실접근 1위계 4명), 제물 서버 검증·2단계 서명/해약, 3개 이상 계약 소프트캡, 계약/권능 지속 저장, 제1위계 4명 능력·패시브 및 가호 연결. [상세/남은 작업](./PACT_TIER1_IMPLEMENTATION_CHECKPOINT_2026-11-18.md).
- **BUILD VERIFIED / JAR PRODUCED:** [Build anomalous-classes #44230634936](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44230634936) **SUCCESS**. `clean build`, 신규 `verifyPactFoundation`, 기존 규칙·회귀·`verify_jar.py` 검사 및 산출물 업로드 통과. [빌드 JAR 및 SHA256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44230634936/artifacts/14395211638).
- **후속 작은 보호 수정:** 실패한 다른 계약서 열람이 전에 승인 대기하던 계약서를 남겨두지 않도록, 새 계약/해약 미리보기 요청을 시작할 때 이전 확인 상태를 항상 폐기. 해당 몇 줄 코드는 이번 문서 체크포인트와 함께 `[skip ci]` 반영하므로 **이 수정 자체는 자동 빌드 이후의 코드**이다. 다음 의미 있는 기능 묶음 빌드에서 재검증.
- **미완:** 제단 월드젠/고위 12명 실전 권능/심화·금기/현현/정식 계약 GUI. 계약술사 전체 완료 아님. **CLIENT RUNTIME TESTED NO / PLAYTESTED NO / MULTIPLAYER TESTED NO.** 사용자는 6직업 구현 후 통합 플레이테스트, 그 이후 Codex 디자인 작업 진행.

---


## 2026-11-18 — 결계술사 전투 코드 1차 검증

- 서버 전투/결계 설치/3종 결계/3보조 주문/HP 자동 성장: [19366ab](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/19366ab3e865526ed220704913836a15a6c0ea86), 클래스 경로 정정 [8ac2478](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/8ac2478b34c86fe892891be5cbafde600b0a6c5d).
- **BUILD VERIFIED / JAR PRODUCED:** [GitHub Actions #44222816576](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44222816576) SUCCESS. Gradle clean build, 신규 `verifyBarrierRules`/`verifyLevelHealthGrowth`, 기존 회귀 검증 및 JAR 확인 성공. [검증된 JAR 및 SHA256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44222816576/artifacts/14391372788).
- **구분:** 첫 성공 이후 빈 장소에 결계를 설치하기만 해도 XP가 지급되는 부적절한 성취 보상을 제거하고 실제 피해 방호/압축 적중/격리 방해/술식탄 적중/순간 방벽 방호 성공에 한해 한 번만 지급하도록 후속 조정. 이 소규모 성취 XP 패치는 `[skip ci]`로 기록하므로 검증 완료 JAR에는 아직 미반영. 후속 기능 단위 빌드에서 같이 확인한다.
- **CLIENT RUNTIME/PLAYTEST/MULTIPLAYER: NOT TESTED.** 투명 3D 미리보기와 결계 외형·전용 VFX, 클라이언트 위치 동기화는 미구현. 6직업 게임플레이 구현 완료 → 전체 통합 테스트 → Codex 시각 작업 순서 유지.

---


## 2026-11-17 — 시작 위치 XP 중복 획득 방지 후 최종 빌드

- **게임 코드:** [e64dfe2](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/e64dfe29862c8e7e13faf251fce5763cc0c3004a). 최초 생존 시작 차원·생물군계는 기록만 하고 XP를 즉시 주지 않도록 정정. 이후 실제 새로운 차원과 생물군계에 진입하면 정해진 최초 보상 지급. 직업 전환 뒤 재지급 불가.
- **BUILD VERIFIED / JAR PRODUCED:** [Actions #44070219486](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44070219486) **SUCCESS**. Java21 `clean build`, RPG XP 보상 곡선 검증, 기존 회귀 검증, JAR 구조 검증, SHA256 및 산출물 업로드 PASS. [최신 검증 JAR 및 SHA256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44070219486/artifacts/14322735997).
- **미검증:** 실제 클라이언트 화면/생존 XP 이벤트 체감/저장 월드 마이그레이션/6직업 멀티플레이 모두 NOT TESTED. P30 성장 30시간 목표와 각 보상량은 실플레이 측정 후 조정 대상.

---


## 2026-11-17 — RPG XP 성장·생존 보상 연결

- **코드 기준 커밋:** [929f643](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/929f64367989b48b8be0e5c406bd4daf196b3c25). Minecraft 1.21.1 / NeoForge 21.1.244 / Java 21. RPG XP 분리·레벨당 3SP·월드 저장 마일스톤·5종 활동 보상을 구현했다.
- **BUILD VERIFIED / JAR PRODUCED:** [Build anomalous-classes #44069240203](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44069240203) **SUCCESS**. `clean build`, `verifyRpgXpCurve`, 기존 통합 검증 작업, `verify_jar.py`, JAR+SHA256 업로드 PASS. [JAR 및 SHA-256 아티팩트](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/44069240203/artifacts/14321504156).
- **규칙:** P30은 시험 XP 곡선(총 713,125 XP에 Lv300), 시간당 XP 상한 없음. 적 처치·광석/원목 채집·첫 제작·발전과제·새 차원/생물군계·기존 정신 지배/인형/기생술사의 첫 진전으로 XP 지급. 직업별 XP/SP/투자 저장과 바닐라 XP 완전 분리. 같은 위치 단기 중복 채굴 및 최초 보상 반복만 제한.
- **마이그레이션:** 기존 schemaVersion 4의 필드를 보존해 schemaVersion 5에서 플레이어 공통 마일스톤 목록만 추가. 기존 저장 파일을 실제 로드한 수동 테스트는 아직 없음.
- **미검증:** CLIENT RUNTIME TESTED NO / PLAYTESTED NO / MULTIPLAYER TESTED NO. 일반 30시간에 Lv300 도달 여부, 실제 제작/전투 이벤트 빈도, 외부 모드 호환 및 소환체 처치 인식은 **추후 게임 안에서 검증**. 기존 6직업 자동 레벨 능력치 연결은 별도 감사 필요.
- **역할 구분:** 이번 커밋은 게임 서버 로직 중심. Codex 담당 UI/모델/애니메이션은 변경하지 않음. 기존 정신·인형·기생 전투 기능 보존.

---


## 2026-11-16 — 기생술사 54종 보존·외부 3계열 특성 묶음 구현·개발 우선순위 전환

- 코드: [`f9a9897c6818a1c535f0988a16db633246e170f7`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/f9a9897c6818a1c535f0988a16db633246e170f7).
- **BUILD VERIFIED/JAR PRODUCED:** [GitHub Actions #43828544203](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43828544203) SUCCESS. JAR `anomalous-classes-0.1.0-alpha.1.jar`, **32,075,489 bytes/189 classes**, [검증된 JAR + SHA256](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43828544203/artifacts/14207094308). `verifyParasiteFoundation`, 타 직업 regression, JAR verifier PASS.
- **기존 54개 기생 프로필·기생 권한/BD/숙련/세이브·6개 클래스 설계 보존.** 외부 20개 모두를 원본 전용 특수공격까지 구현한 것으로 간주하지 않는다.
- V+5 `mowziesmobs:grottol` 재빠른 질주: 원본 숙주 실물에 대해 지면·전방 충돌·수중 조건을 검사해 실제 이동 임펄스를 주며 손상 없는 반짝임/소리로 보조. **18초 쿨다운**, 공격 공통 후딜 0. 그로톨 본체는 숙련0부터, 그로톨 숙련100 이후 다른 숙주에서도 가능.
- V+6 `mowziesmobs:bluff` 지면 충격: 숙주 눈으로 9블록 내 **실제 지면 위 표적**, 벽 가림·친선/팀·PvP 권한 확인 후 5HP 공격·수직 밀림·바닥 블록 입자/충격음. **23초 쿨다운, 3초 공통 공격 후딜**. 블러프 본체는 숙련0부터, 숙련100 후 다른 숙주에 계승. 블록 파괴/소환체 생성 없음.
- `mutantmonsters:spider_pig`: 내장 환경형 **벽 타기 + 점프 0.55**를 숙련0에 제공, 해당 종 숙련100에 다른 실숙주에도 자동 계승; 기존 거미/슬라임과 중복 이동력 급증 방지 규칙 보존.
- **출처/표현 구분:** 그로톨은 빠른 도주, 블러프는 지면 상승 공격, 스파이더 피그는 벽 타기/도약이 원본 모드 행동의 근거. 이번 구현은 해당 행동을 참고한 **게임 자체의 컨트롤 어댑터**이며 **외부 모드 내부 애니메이션/AI 메서드를 직접 호출하거나 완전 재현한 것이 아님**. 외부 라이선스 자산 재배포 없음.
- deterministic 검사: 스파이더 피그의 native vs mastery99/100 환경형 능력, 그로톨 지면/수중/충돌 차단, 2종 지원 ID와 핫키, 개별·공통 쿨다운 전이, 기존 54종·세이브·기본 전투/숙주 판정 검사 PASS.
- **CLIENT RUNTIME TESTED: NO / PLAYTESTED: NO / MULTIPLAYER TESTED: NO.** 외부 모드 + 최신 JAR 동시 기생 시연, 클라 렌더/동작 타격감, 특수 본체 애니메이션, 소유권·네트워크 및 저장/재접속 세션은 현재 빌드만으로 검증되지 않음.
- **개발 우선순위 조정:** 기생술사는 계속 종별 기술을 무제한 추가하는 대신 **현재 단계의 기능 개발을 여기서 멈추고, 실제 플레이 QA를 위한 체크리스트로 미완료 항목을 이관**. 다음 구현은 기존 확정 기획의 **결계술사**: 방어/압축/격리 독립 3결계가 실제 전장에 함께 존재하는 플레이 사이클을 한 작업 단위로 구축. 현행 사용자가 확정한 입력 `R 미리보기→R 설치 / Z 유형 / X 크기 / G 최근 성공 즉시 시전` 유지. 여섯 직업을 두루 완성한 뒤 전체 멀티/클라 통합 QA로 복귀. 이 선언은 **기생술사 품질 완료/실제 플레이 통과**를 의미하지 않는다.


---


## 2026-11-16 — 기생술사 실숙주 상호작용·대형 근접 타격·탑승체 순간이동

- **구현 소스:** [`f3098fc173f9690ea2b65f7f5c5c5df5a93115f3`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/f3098fc173f9690ea2b65f7f5c5c5df5a93115f3), standalone verifier 접근 제한 수정 [`e909e5726a4c10fa7c72c602c81066d1ea1a1139`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/e909e5726a4c10fa7c72c602c81066d1ea1a1139). 기존 바닐라 **34종 + 외부 20종 = 총54 숙주** 및 타 직업/데이터/외부 모드 고정 manifest 유지.
- **BUILD VERIFIED / JAR PRODUCED:** [Build anomalous-classes #43824126337](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43824126337) **SUCCESS**, `anomalous-classes-0.1.0-alpha.1.jar` **32,070,688 bytes / 188 classes**. [JAR+SHA256와 검증 기록](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43824126337/artifacts/14204724896). `verifyParasiteFoundation` PASS: 54 hosts, original-host interaction reach, giant melee cone, mounted teleport projection, cooldown, input, mastery and NBT. 기타 직업/스킬트리/UI layout/JAR 검사 포함 기존 build PASS.
- **바닐라 생존 조작을 버리지 않고 숙주 눈 기준 재검증:** 신규 `ParasiteHostReachService`가 기생 중 실제 player 블록/엔티티 도달 거리 속성에 **일시적인 +2.75 블록 network reach buffer**를 주고, 채굴 시작/블록 우클릭·엔티티 우클릭·블록 파괴 완료 시 **서버에서 원본 숙주 눈높이·시선·시야 가림·실제 사거리**를 독립 확인한다. 원본 플레이어 인벤토리/도구/아이템·제작/상자·일반 채굴 처리와 소유권/도전과제 경로를 보존. 호스트 없는 플레이어나 클래스 변경/사망/로그아웃/자발적 이탈 시 reach modifier 삭제; 기존 속성 모디파이어는 삭제하지 않는다. 기존 상호작용의 새로운 서버 권한 우회 금지.
- **큰 몸체 근접 판정:** `ParasiteHostCombatService`는 플레이어 기본 사거리와 원본 Mob 폭을 이용해 최대 **5.5블록** 내에서 근접 가능 범위를 제한적으로 넓힌다. 기존 숙주 눈높이 레이캐스트를 1순위로, 그 결과가 없을 때만 대형 몸체의 **좁은 전방 몸통 공격 범위**를 검사한다. 벽 뒤 대상·후방 대상은 원칙적으로 제외하고, 공격/드롭/인챈트/무기 내구도/기여도는 기존 서버 `owner.attack` 경로 사용. 공격의 최종 feel, 원본 애니메이션·히트박스는 미검증.
- **엔더맨 수동 순간이동·자동 회피에서 탑승자 보호:** 이동 후보가 원본 Mob의 충돌 없는 발판/로드된 청크/월드 보더를 충족하는지뿐 아니라 실제 플레이어가 숙주 승차 위치에 들어갈 **실제 몸체 충돌·머리 공간**도 확인. `host.teleportTo` 성공 후 실제 owner 승차 상태 복원 시도, `host.positionRider(owner)`, `owner.connection.resetPosition()`, `ParasiteService.syncView(owner)`를 사용해 원본 몸+탑승자 클라이언트 상태를 갱신. 착지/승차 복구가 실패하면 기술은 실패로 처리. 쿨다운은 이전 도입한 성공 결과 기반 `castIf` 계약을 유지.
- **회귀 검증:** 상호작용 cap, 정면/후방·횡방향 시야 검사, 대형 공격 보너스 상한과 뒤쪽/작은 몹 제외, 호스트 원위치·승차점 이동량 일치 등 순수 규칙 fixture PASS. 기존 54종, 외부 20 exact class, BD/마스터리, 생체 데이터/저장·전투 쿨다운 테스트 유지.
- **실패 후 수정 사실:** 최초 빌드 [#43823909989](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43823909989)는 별도 verifier에서 새로운 policy 함수에 접근할 수 없어 실패. 해당 함수만 public으로 바꾼 뒤 #43824126337 재검증 성공, 기존 테스트·콘텐츠 축소 없음.
- **실행하지 않은 것:** **CLIENT RUNTIME / ACTUAL PLAYTEST / MULTIPLAYER TEST = NO.** 서버 패킷과 클라이언트 블록 outline의 도달 거리 표시 일치, 손실/연속 입력, 승차체 순간이동 시 멀티 좌표 동기화·크기별 좌석/천장 충돌, 블록 파괴 후 리소스 드롭, 상자/문/우클릭 모드 호환, 대형 몹 애니메이션과 손맛은 실게임 검수가 필요. [직전 검증된 외부 13 JAR 동시 서버 부팅 #43741441267](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43741441267)은 별도 이전 단계이며 **이 변경 커밋의 외부 모드 플레이테스트가 아님**.


---


## 2026-11-16 — 숙주 직접 조작 안정화: 입력·시선·AI·무효화 복구

- **구현 코드:** [`b217a05fb73e04ba834ac216b0d2f94d4d42817d`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/b217a05fb73e04ba834ac216b0d2f94d4d42817d). 기존 숙주 바닐라34/외부20 **54개 프로필 보존**. 기존 외부 모드 9+6, 저장 NBT 키, 종족 직접 능력 슬롯, 다른 직업 변경 없음.
- **BUILD VERIFIED / JAR PRODUCED:** [GitHub Actions Build #43744893340](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43744893340) **SUCCESS**. `anomalous-classes-0.1.0-alpha.1.jar` **32,064,956 bytes, 187 classes**. [JAR+SHA256 artifact](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43744893340/artifacts/14173509953). `verifyParasiteFoundation`, `verifyPuppeteerFoundation`, `verifyGraphSkillTreeRuntime`, UI/layout/resource verification and JAR integrity checks PASS.
- **Stationary aim bug:** previously host yaw/head/pitch rotation was updated only while horizontal input had movement. While stopped, the player could turn their camera and the authoritative original host would remain facing its prior direction. Moved `setYRot`, `setYHeadRot`, `setYBodyRot`, `setXRot` into a fresh-look-input path **independent of planar movement**; no empty-key 0° forced turn after packet expiration. Client stays the input/view capture point, server the authoritative world entity.
- **Shared deterministic motion math:** new `ParasiteMotionRules.java` validates finite camera yaw/pitch, keymask, maximum packet staleness (10 server ticks and monotonic age), normalizes diagonals, prevents backward/forward co-press from triggering sprint, normalizes yaw and bounds pitch-controlled water ascent/descent. `ParasiteService.movement` now also verifies the current claimed original host before accepting rotation/keys. Server still derives all speed, damage, target and world effects; no client coordinates.
- **External Mob direct control:** while actively riding the claimed original Mob, if third-party AI unexpectedly becomes enabled between ticks, stop navigation and restore NoAI. This prevents concurrent AI pathfinding and player movement competing for a single host; it does not claim native scripted attacks are reproduced.
- **Stale saved host recovery:** if the exact registered external EntityType still exists but Java class fingerprint changed on entity join, detach the present player from that invalid original host, stop that host's per-host ability effects, clear in-flight input/possession, restore original NoAI state, release only the current matching claim and resync human health/camera. Existing unloaded-host claim preservation for valid entities remains.
- **Deterministic regression verifier:** invalid keymasks, NaN/infinity and pitch range; 10-tick freshness boundary and clock rollback; 0-movement fresh look; 0° forward and diagonal normalization; reverse+sprint rejection; ±90° underwater pitch and bounded swim speed; wrapped yaw; 54 profiles, 20 external fingerprints and previous saved masteries/cooldowns all pass. This fixture is **CODE/RULES TESTED**, not an in-game mouse/collision test.
- **Earlier external pack simultaneous server test remains:** [#43741441267](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43741441267) PASS 20/20 classes, 13 server JARs. The present commit did **not** rerun a dedicated external pack with player-connected possession.
- **CLIENT RUNTIME TESTED: NO / ACTUAL PLAYTESTED: NO / MULTIPLAYER TESTED: NO.** Real client camera rotation when stationary, walk/jump/collision per original body, dismount resistance, external AI resumption, backup host in unloaded chunks, mining from original host eye, performance/animation still require actual gameplay QA before declaring the experience complete.


---


## 2026-11-16 — 기생술사 계승 전투 안전성 + 파괴수 포효 + 거북 방어

- **소스 변경:** [`c122b90808c3b02523ab6ca7cb101cf48e506e21`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/c122b90808c3b02523ab6ca7cb101cf48e506e21). 바닐라 34 + 외부 20 = **54개 원본 숙주 프로필 유지**. 타 직업/기존 저장 키/고정 외부 모드팩 9+6 구성 불변.
- **BUILD VERIFIED / JAR PRODUCED:** [Build anomalous-classes #43743671415](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43743671415) **SUCCESS**. `anomalous-classes-0.1.0-alpha.1.jar`: **32,063,691 bytes, 186 classes**, [JAR·SHA256 artifact](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43743671415/artifacts/14172778208). `verifyParasiteFoundation`, `verifyPuppeteerFoundation`, `verifyGraphSkillTreeRuntime`, 전체 기존 project 검사, JAR 구조 검사 PASS.
- **원인 수정 — 전투 쿨다운:** 기존 가디언 광선/엔더맨 순간이동은 실제 피해·위치 변경을 먼저 실행하고 이후 `ParasiteTraitSavedData.cast`로 공통 후딜/개별 cooldown을 확인했다. 이전 공격의 공통 회복 중 다음 기술이 **쿨다운 소비 없이 효과만 일으킬 수 있는 실행 순서 결함**을 수정했다. `ParasiteTraitSavedData.castIf`가 먼저 권한/개별·공통 쿨다운을 확인하고, 같은 서버 스레드에서 효과를 시도하며, **유효한 효과가 성공했을 때만** 영구 cooldown을 기록한다. 오류 또는 목표/착지 실패는 cooldown 미소모. transient 재진입 플래그로 피격 콜백 중 기술 재실행 차단. 기존 `cast` API와 NBT 스키마 유지.
- **고유 직접 발동 추가:** 파괴수(`minecraft:ravager`)가 선천으로 쓰거나 파괴수 종 숙련100 달성 후 다른 몸에서도 V 모드 **숫자 4(코드 슬롯3)**로 사용. 5블록 이내 벽으로 가려지지 않은 적에게 기본 피해 6 후보와 밀쳐내기, 40초 개별 쿨다운/3초 공격형 공통 후딜(후보). 유효 피격 대상이 없다면 시전하지 않음. 플레이어·다른 직업의 지배체·기생 소유물·길들인 동물 등 기존 friendly-fire 권한 적용. 첫 기본 서버 효과음·파티클 적용, **원본 Ravager 포효 애니메이션의 최종 시각 재현은 미완료**.
- **상시 생존 특성:** 거북(`minecraft:turtle`)이 현재 숙주이거나 해당 종 숙련100이면 현재 숙주에 일시적 밀침 저항 속성 `+0.35` 후보. 기술 모드 V, 숫자키, 추가 자원과 무관하게 상시 적용. 숙주 이탈 시 transient modifier와 HP modifier 복구; 다른 종의 base knockback resistance를 삭제하지 않음. 숙주 스탯 주기 갱신 또는 신규 기생 시 적용.
- **외부 호환 실패 경계:** 외부 모드 업데이트로 기존 `EntityType` ID가 유지되더라도 실제 Java 클래스가 지정된 `expectedClass`와 다르면 서버 `onEntityJoin`에서 기존 숙주의 원래 AI를 복원하고 그 원본 claim을 해제해, 무한 NoAI/frozen body 상태가 남지 않도록 수정.
- **검증된 회귀:** 시전 중 실제 효과 콜백 전에 공통 후딜을 검사하는지, 거절된 광선/순간이동이 콜백을 실행하지 않는지, 무효 대상·실패 시전이 cooldown을 소비하지 않는지, 같은 동기 콜백에서 재진입이 차단되는지, 거북 native/숙련99·100, 54종/외부20종 기존 프로필·지배/인형술사 회귀 테스트.
- **별도 실제 서버 동시 부팅 정본:** [이전 외부 통합 #43741441267](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43741441267)에서 이미 20/20 외부 원본 클래스 및 13 JAR 동시 부팅 PASS. 이번 코드 커밋은 **일반 game build만 재검증했으며 변경된 포효/거북·updated host reload를 실제 월드에서 직접 실행한 테스트는 아님**.
- **CLIENT RUNTIME TESTED: NO / PLAYTESTED: NO / MULTIPLAYER TESTED: NO.** 파괴수 포효 적 대상, 벽 시야, sound/VFX sync, turtle knockback actual physics, camera/mount/dismount, mod class change on real persisted host는 실게임 검증이 필요. 기능 카탈로그 수를 완성도 지표로 오인하지 말 것.


---


## 2026-11-16 — 실외부 모드 20종 기생 어댑터 검증 및 54종 숙주 통합

- **게임 코드:** [`b45e05dd2d006e0543211a6410bf329b622b8d10`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/b45e05dd2d006e0543211a6410bf329b622b8d10) + 첫 컴파일 오류를 바로잡은 [`001b52750e110b10f25556624ed21643b655a83a`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/001b52750e110b10f25556624ed21643b655a83a). [통합 감사 워크플로 `1d384ee`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/1d384eeb320a9d473a9ad6fee2b1eb0d4c22aead).
- **BUILD VERIFIED / JAR PRODUCED:** [Game build #43741286060](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43741286060) SUCCESS, `anomalous-classes-0.1.0-alpha.1.jar` 32,061,417 bytes / 186 classes. [JAR+SHA256 artifact](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43741286060/artifacts/14172467653). 관련 `verifyParasiteFoundation`, 다른 직업·스킬트리·JAR 검증 PASS.
- **DEDICATED SERVER CO-LOAD / EXTERNAL CLASS REGISTRY VERIFIED:** [External pack integration #43741441267](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43741441267) SUCCESS, [감사 JSON/원본 서버 로그 artifact](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43741441267/artifacts/14172409041). NeoForge 21.1.244 / Java 21, 외부 서버 필수 JAR 12개 + 우리 모드 JAR 1개 동시 로딩·월드 시작·정상 종료.
- 네 모드의 실제 런타임 레지스트리에 외부 엔티티 유형 **256개**, 그중 `Mob` 인스턴스 **149개** 등록 확인: Born in Chaos **98/84**, Cataclysm **103/39**, Mowzie's Mobs **41/18**, Mutant Monsters **14/8**(표기 유형/Mob). 인스턴스 생성 검사 오류 **0건**.
- **선정한 20개 호스트 모두 실제 EntityType ID와 Java 클래스 fingerprint 일치(20/20)**. 새 구성 총 **바닐라 34 + 외부 20 = 54종**. 출처별 외부 프로필 수: Born **10**, Cataclysm **7**, Mowzie **2**, Mutant **1**. 네임스페이스와 클래스가 예상과 다르면 서버가 해당 기생 시도를 거부한다. 다른 몹·보스는 등록만 됐다고 자동 기생 불가.
- 외부 몹은 원본 `Mob` 몸 1기를 사용해 서버 권위의 침투·기본 이동/근접 공격·BD·숙련·사망/이탈 로직을 공유한다. **특수 AI, 고유 투사체/보스 phase, 애니메이션 재현 및 능력 완성까지 보장하지 않는다.** 외부 `deepling` 계열의 내장 수중 적응·`baby_spider`의 벽 타기를 공통 환경형 속성으로 등록해 해당 종 숙련100 이후 타종에 영구 계승, 바닐라 거미·가디언·슬라임 등 기존 원리는 유지.
- 별도 클래스 실행/JAR이 없는 일반 서버에서도 외부 모드 의존성이 강제되지 않는다. 외부 몹이 실제로 없으면 해당 `EntityType`을 만날 수 없으며, 코드에는 제3자 클래스를 직접 import하지 않고 문자열 ID+실제 클래스 비교로 검증한다. 정확한 고정 버전은 [`pack-source.json`](./modpack/pack-source.json).
- 명시적 기생 제외 보스: `cataclysm:ignis`, `the_harbinger`, `netherite_monstrosity`, `mowziesmobs:ferrous_wroughtnaut`, `frostmaw`, `mutantmonsters:mutant_zombie`, `mutant_creeper`, `born_in_chaos_v1:supreme_bonescaller`. 관련 원본 phase·AI·보상 어댑터 제작 전에는 허용하지 않는다.
- 첫 CI [#43741135487](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43741135487)은 이동 메서드의 중복 `species` 지역변수 선언 때문에 컴파일 실패. 정확한 중복 선언 제거 뒤 게임 build 및 외부 동시 로딩을 모두 다시 검증해 통과.
- **실제 CLIENT RUNTIME / PLAYTESTED / MULTIPLAYER TESTED = NO.** 개별 신규 20종의 탑승, 원본 AI 해제·복귀, 타격/무기/애니메이션, 이동·카메라 손맛, 보스 전투와 드롭/서버 지연은 미검증. 외부팩 통합 서버 부팅과 20/20 엔티티 실등록 확인은 **실게임 기생 조작 성공을 뜻하지 않는다**.
- [외부 20종 전용 선정·검증·잔여 QA 기록](./modpack/EXTERNAL_HOST_RUNTIME_BINDING_2026-11-16.md) 참고.


---


## 2026-11-16 — 34-species data-driven original-host catalog

- Source [`d52996e432ab39dbd95ba3a566ff3fd98bc41207`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/d52996e432ab39dbd95ba3a566ff3fd98bc41207) (`main`).
- [**Build anomalous-classes #43735461247**](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43735461247) SUCCESS. **BUILD VERIFIED / JAR PRODUCED** — `anomalous-classes-0.1.0-alpha.1.jar` **32,056,584 bytes / 185 classes**. [Deliverables with JAR and checksum](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43735461247/artifacts/14170476905), [logs](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43735461247/artifacts/14169624215).
- Replaced source-only `Map.of(...)` in `ParasiteRules` with bundled strict, validated [JSON host profile catalog](./src/main/resources/data/anomalousclasses/parasite/hosts.json). Entries declare `id`, `requiredBd`, `intrusionTicks`, `speedFactor`, `adapter` and `innateJump`. Exact registered mob ID (not wildcard or tag) is the eligibility key. Existing original 10 specs remain unchanged. **24 additional vanilla ground species; 34 total explicitly declared host profiles.**
- Common original-mob logic reuses single UUID ownership, NoAI/restoration, host-eye camera/attack/LOS, permanent BD/mastery, save data, lockout, multiplayer ownership checks and movement. No copy-spawning or fake substitute mobs.
- Added native and mastery100 transferred environmental jump profiles (rabbit, goat, horse, donkey, mule, frog), conserves stronger native slime impulse, and treats cave spider as native spider wall-climber with mastery100 transfer. No ability equipment slots or new currency.
- Existing tamed `TamableAnimal` protection extended to **tamed `AbstractHorse`**. Hosts already being ridden or themselves riding another entity remain barred, as before. Villagers, absent scripts, tamed animals and externally owned bodies remain barred.
- The **24 new entries are generic walking/jumping/basic melee** support, NOT their entire native AI, special abilities, riding inventory, boss phases or combat spell mechanics. In particular the ravager roar/stun, piglin ranged actions, fox target behavior and underwater turtle/frog locomotion are not yet fully adapted. Certain mobs/animations may fail to feel good as player-controlled hosts until actual playtests.
- Non-vanilla entities are **not registered** in this catalog yet. Modpack selections stay fixed at 9 gameplay/QoL mods +6 libraries and their external-pack server smoke was previously run separately. Schema is namespace-aware; adding a known third-party EntityType still requires verified compatibility, valid custom AI/animations, hitboxes and boss-state transitions. The combined class mod + 15 dependencies and actual external boss/host interaction **NOT TESTED**.
- Deterministic verifier passed for all 34 explicit profiles, 24 additions, unsupported ranged/flying/external boss exclusions, 99↔100 jump inheritance, preexisting guardian/enderman/slime/creeper ability gates, save data and cooldown restore. Existing class management / graph skill tree / puppeteer checks passed, and JAR verification passed in the same workflow.
- **CLIENT RUNTIME / ACTUAL POSSESSION OF ALL 34 / MOUNT & MOVEMENT PHYSICS / VISUAL QA / EXTERNAL CO-LOAD / MULTIPLAYER = NOT TESTED.** BUILD VERIFIED does not claim in-game quality. Keep expanding body-type-specific adapters and testing before treating all native species skills as complete.


---


## 2026-11-16 — Parasite coherent species/gameplay bundle: guardian and enderman

- Latest source commit [`b976a5be0`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/b976a5be0db80680f57683745a2f05ac3617a0c7).
- [**Build anomalous-classes #43729597678**](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43729597678) **SUCCESS, BUILD VERIFIED, JAR PRODUCED**. `anomalous-classes-0.1.0-alpha.1.jar` 32,053,032 bytes, 185 classes. [Packaged deliverables](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43729597678/artifacts/14167608277).
- Expanded full server-owned host adapters from 8 to **10 species** with native and permanent mastery100 inheritance: Guardian aquatic adaptation + 14-block aimed beam/24-second cooldown; Enderman short safe-ground teleport/28-second cooldown plus projectile-only conditional 35% successful dodge when a safe destination exists. Trial gates Guardian600BD/Enderman900BD. Both have 160-tick basic intrusion.
- Guardian water adaptation refills oxygen for the actual Mob host and its passenger only while inhabited/in-water, and derives vertical swim movement from actual camera pitch. Full mastery transfers environment-only aquatic adaptation and directly activated guardian beam to other hosts.
- Enderman combat dodge triggers only in server `LivingIncomingDamageEvent` addressed to a possessed original host and caused by a physical `Projectile`, requires an available safe landing space and tracks projectile UUID/tick to avoid repeated dodge rolls. Manual blink scans only already loaded, solid-supported, collision-free, nonfluid and border-valid positions. Invalid target/movement requests do not burn cooldown.
- Existing V direct slots: 1 creeper, 2 guardian, 3 enderman. Independent persistent cooldowns; 60-tick shared offensive cooldown applies to creeper and guardian, not passive survival skills or blink.
- Fixed camera aim control direction after `setCameraEntity(host)`: copy active-camera rotation to the owning player for input transfer rather than reset host yaw/pitch from stale LocalPlayer after every mouse movement. No new HUD or UI asset changes.
- Tests: `verifyParasiteFoundation` 99/100 mastery boundaries, 10-species gates, Guardian NBT and newly exercised saved cooldowns; graph skill tree, Puppeteer, layout and JAR checks succeeded.
- **NOT PLAYTESTED / NOT CLIENT RUNTIME TESTED / NOT MULTIPLAYER TESTED.** Actual projectile evasion, guardian swim pitch and laser effects, riding teleports, camera feel and input alignment require in-game validation. Basic particles/sounds are not a final VFX quality pass.
- [Implementation checkpoint](./PARASITE_IMPLEMENTATION_CHECKPOINT_2026-11-15.md) includes remaining scope and prior verified runs.

---


## 2026-11-15 — Parasite look synchronization, melee input and slime elasticity

- **Implementation:** [`01d50f7d62eae97d01199e0f8dc5ad7533611a3a`](https://github.com/q93503128-a11y/minecraft-java-mod-builds/commit/01d50f7d62eae97d01199e0f8dc5ad7533611a3a), `main`.
- **CI:** [Build anomalous-classes #43727647235](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43727647235) SUCCESS, **BUILD VERIFIED / JAR PRODUCED**. Packaged JAR `anomalous-classes-0.1.0-alpha.1.jar`, 32,044,952 bytes, 184 classes. [Deliverables artifact](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43727647235/artifacts/14166767379), [logs](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43727647235/artifacts/14166982099). The separate `cd-a15-export-exact3` workflow failed and is unrelated to this project-specific build.
- `ParasiteMovePayload` now carries yaw **and pitch**. Server rejects invalid masks, nonfinite directions and pitch outside ±90°, storing direction in an owned Motion snapshot. `ParasiteService.viewDirection()` derives current look for both host-eye intrusion and `ParasiteHostCombatService` attack; when no recent motion packet it falls back to the player look. The host's pitch follows the motion snapshot rather than stale passenger yaw/pitch.
- Client attack input is intercepted for **entity/miss** while the camera controls a real host; server raycasts target and block collision from the host. A real hit on a block retains vanilla mining. Nonparasite clients no longer transmit parasite motion packets merely for riding unrelated mobs.
- Slime is now an eligible original living host (BD180, initial intrusion110 ticks, movement speed 1.00; **candidate values**, not approved balance). Slime innate ground jump impulse0.58, mastery100 enables a 0.50 passive jump on other hosts and halves their fall damage; mastery99 has no transferred benefit. Jump is possible from a standstill and has no separate cooldown. Natural slime fall immunity remains governed by vanilla.
- `ParasiteFoundationVerifier` PASS: exclusive claims, growth, lockout, milestones, actives, trait cooldown saving, **slime BD gate/99 vs100 mastery boundary/elastic landing factor**. Existing `verifyGraphSkillTreeRuntime`, `verifyPuppeteerFoundation`, UI static and other Gradle checks also passed in the same run.
- **CLIENT RUNTIME / CAMERA ORIENTATION / ACTUAL COMBAT-MINING / SLIME JUMP PHYSICS / PLAYTEST / MULTIPLAYER = NOT TESTED.** Build/fixture validation is not an in-game collision or UX test. In particular, test mouse look after camera transfer, rapid R transfer, first/third person, slime size variants, block-hit vs enemy-hit actions, repeated Space, fall landing/collisions, camera restoration on host death/dimension exit, and host-eye versus player-eye reach.

---


## 2026-11-15 — Parasite original-host camera and authoritative melee checkpoint

- **Gameplay commit:** `29eacf9025584d4b8f8f79c9aed203acc497cc5f`.
- [**Build anomalous-classes #43725526476**](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43725526476): **SUCCESS / BUILD VERIFIED / JAR PRODUCED**. Verified packaged JAR `anomalous-classes-0.1.0-alpha.1.jar`, 32,044,062 bytes, 184 compiled classes. [Deliverables](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43725526476/artifacts/14165683534).
- Existing deterministic `verifyParasiteFoundation` (claims/BD/milestones/death/skills/trait cooldown persistence), Puppeteer and graph-skill-tree checks passed. **No in-game camera, combat, or multiplayer test was run.**
- Implemented server-issued `ParasiteHostViewPayload` binding local camera to the original controlled Mob entity ID+UUID only when the actual passenger vehicle matches. Local camera automatically restores on release, host death, respawn, logout/world swap, or dimension/class change. The server resends host view on successful possession/re-mount/relogin. Client copies local view rotation to host for first-person alignment; authoritative movement and look validation remain on server.
- Added `ParasiteHostAttackPayload`: a target-free single attack intent. Server independently searches for the nearest physically ray-intersected living target from the **host eye**, applies block occlusion, caps reach to vanilla-sized values, checks alliance/PvP/owned puppets/dominated creatures/other parasite hosts and normal vanilla attack cooldown. It then invokes the standard `ServerPlayer.attack` pipeline for weapon effects, damage attribution, drops and XP. Direct vanilla attack packets are canceled while host-controlling to resist double attacks.
- Living incoming damage to the passenger redirects to the original host exactly once; a failed host hurt no longer applies a second independent hit to the player.
- Player remains original inventory/XP and block-interaction authority. Camera is local visual state, not a separate spawned player/entity. **Third-person remote-player floating passenger visibility, real movement/camera interpolation, block interaction reach from different host heights, cross-dimensional chunk unloading and multiplayer latency remain explicit QA gaps.**
- Continued scope and handoff: [PARASITE_IMPLEMENTATION_CHECKPOINT_2026-11-15.md](./PARASITE_IMPLEMENTATION_CHECKPOINT_2026-11-15.md).

---


## 2026-11-15 — Parasite V inherited skills / Creeper burst checkpoint

- Implemented commit: `3b8cd95f8c99ef5c218c9a27dfce3344f991bbe7`.
- CI [#43722781049](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43722781049): **SUCCESS, BUILD VERIFIED, JAR PRODUCED**, packaged JAR 32,034,081 bytes, 180 compiled classes, SHA-256 generated in artifact.
- JVM `verifyParasiteFoundation`: PASS including exclusive host claim, BD and survival milestones, death lock, Z/X/C, inherited cooldown and SavedData roundtrip. Existing puppet and six-class graph checks also ran in this build.
- New V ON/OFF inherits direct ability number-key input (1-9, 0), server-confirmed mode with authoritative per-ability checks and persistent ability cooldowns. Creeper BD240 host and native/inherited blast adapter (100 mastery cross-species); original host death vs inherited HP feedback preserved. 11+ ability input paging/HUD not yet implemented.
- Source of detailed behavior and untested conditions: [PARASITE_IMPLEMENTATION_CHECKPOINT_2026-11-15.md](./PARASITE_IMPLEMENTATION_CHECKPOINT_2026-11-15.md).
- **CLIENT RUNTIME / PLAYTEST / MULTIPLAYER: NOT TESTED**. The initial CI failed one sound-holder type; fixed before the final successful run.

---


## 2026-11-15 — Puppeteer integrated combat and modular workshop checkpoint

### Source-of-truth scope
Implementation is in `projects/anomalous-classes/`. Authoritative gameplay rules come from `classes/PUPPETEER.md`, `PUPPET_ACTIVES_AND_GROWTH.md`, `PUPPET_COMBAT_MATRIX.md`, `PUPPET_CRAFTING_ECONOMY.md`, `PUPPET_SCALE_AND_WORKBENCH.md`, `PUPPET_MILESTONES.md`, `D09_DIRECT_SKILL_KEYBIND_AND_CLASS_COMMANDS_V1.md` and `D11_FINAL_PLAY_RULES_BEFORE_VISUAL_2026-11-08.md`. User's most recent direction: **finish Puppeteer as a connected system, then continue other classes in a new chat without repeated partial playtests**.

### Integrated gameplay mechanics
- `R`: **free / no-cooldown target order**. The server selects only a loaded hostile target in line of sight and range. It does not reset the attack timer; the existing Mental Dominator hold-to-intrude R action is preserved by a server class check.
- `Z` **String Pull**: one owned, aimed puppet within 12 blocks. The complete path is prevalidated for actual body collision, world border, walkable floor, and fluids. On acceptance the puppet moves in real, collision-checked steps rather than teleporting. Candidate cooldown: 16 seconds.
- `X` **Emergency Stitch**: one aimed, deployed, damaged puppet within 8 blocks. The server computes a capped 18% maximum-HP restoration (with emergency-repair passive bonus), consumes actual vanilla structure materials, heals once, and synchronizes the HP snapshot. Candidate cooldown: 24 seconds; failed casts are free.
- `C` **Link Drive**: 6-second owner-wide active-puppet attack-damage ×1.20 / attack interval ÷1.10 buff, cooldown 30 seconds. The server only accepts a cast if at least one live deployed owned puppet is in the player's current dimension. Damage and interval are applied once at the actual attack, without HP increase, target retarget or timer reset. World SavedData persists **all 3 cooldowns and the drive expiry** across relog/world reload. An unloaded puppet receives only any time still remaining.
- **Single workbench**: starter crafting; full repair; size expansion; permanent disassembly with a separate destructive confirmation; and **modular refit** of the existing puppet's frame, weapon or drive core. Three frames × three devices × three specialized cores = 27 specialization combinations; basic neutral core remains available separately. The workbench uses one screen, with server-calculated material quotes, item authentication and replay-resistant CAS revisions.
- **Physical module item**: swapping parts returns the outgoing part as a reusable, non-stackable item, with its type, frame scale and conservative retained condition. This is distinct from converting it to raw material. An inventory-held matching module can be installed directly; otherwise the server consumes only the candidate raw-material cost. Any swap subtracts the outgoing part's canonical paid materials and adds the incoming part's canonical materials exactly once to the existing puppet material ledger; UUID, owner, health ratio (never improves merely by swapping), attack recovery and server revision persist. Normal/broken dismantling remains strictly bounded by actual paid material.
- **27 role behavior foundation**: blade close-range attack, launcher real server-spawned non-recoverable projectile and spacing, shield physical defensive positioning/partial blocking. Specialized swift/stable/output cores affect attack interval, HP/mitigation, damage and knockback. The model switches actual blade/launcher/shield meshes, with a heavy-frame chest brace; **final art/animation quality is not verified**.
- **FOLLOW/STAY**: sneak-right-click a deployed owned puppet outside combat to toggle a persistent server-validated hold anchor. In STAY the puppet only fights near that anchor and returns to it after threats. Recall/class change removes the hold so a later deployment does not follow a stale location. Basic right-click still recalls.
- Linked already-purchased passives to HP/weapon damage, material use and refunds, movement speed, deployment slots, target command distance, incoming damage, emergency stitch and selected high-rank combat behavior. `module_adaptation` rank 20 enables one LOS-checked short secondary blade strike every third successful primary hit, narrows launcher dispersion, and ranks 10/30 modestly increase real shield interception geometry. `response_attunement` rank 10 prioritizes a valid enemy that last attacked the owner. Other milestone designs remain work items, **not secretly declared implemented**.

### Verification evidence
- [Active ability integration run #43712379602](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43712379602): **SUCCESS / BUILD VERIFIED**.
- [Modular refit run #43713540476](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43713540476): **SUCCESS / BUILD VERIFIED / JAR PRODUCED**, including the JVM fixture covering cooldown persistence, three initial devices, 15 frame-size prices, four drive-core prices, CAS refit material conservation and old-part material restoration. First compile attempt failed a nested tooltip parenthesis and was repaired in `5898b301a035422de525566197fc8f59f1b16a31` before the successful run.
- [Final integrated Puppeteer CI #43714568562](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43714568562) **SUCCESS** at code HEAD `88c818e220b4e2a27afc708a9a4f825bb74fa4ab` after FOLLOW/STAY and combat milestone integration. `verifyPuppetAssets` PASS; `verifyPuppeteerFoundation` PASS: three cooldowns+saved Link Drive, 15 frame-size costs, three combat devices, four core paths, refit ledger, saved guard anchor, repair and salvage CAS. **BUILD VERIFIED / JAR PRODUCED**, deliverables artifact `14161818133` (name `anomalous-classes-0.1.0-alpha.1-deliverables`), logs artifact `14162380200`. **CLIENT RUNTIME / PLAYTEST / MULTIPLAYER / PERFORMANCE PROFILING = NOT RUN**, no fabricated results.

### Known production / QA gaps, not claims of completion
- **CLIENT PLAYTEST NOT RUN; MULTIPLAYER NOT TESTED.** Verify actual server/client combat and model rendering, physical pull in half-block terrain, real projectile ownership/ally shielding, death/drop handling, chunk unload/rejoin and time persistence in Minecraft 1.21.1 / NeoForge 21.1.x before final release.
- Part items currently retain module *type, size and a conservative puppet-condition snapshot*, **not independent damaged-part history or nested upgrade trees**. Specialized frame/core recipes use **tunable proposed raw costs**, not user-confirmed final balance.
- Character-facing polish remains under Codex's `ui/WORK_OWNERSHIP_AND_UI_HANDOFF_2026-11-13.md`: actual silk strings connecting player to articulated joints, higher-quality model/texture/animations, damage/pull/guard VFX and sound, workshop rotating 3D preview, clear current slot/control-state display, responsive layout and in-game screenshots at supported GUI scales. The current code is a playable **implementation candidate**, not visually approved/finished.
- Outstanding milestone-specific effects (including all 10/20/25/30/40 rank choices), truly independent component wear, detailed ally/party compatibility, PVP-specific tests, per-fame combat balancing, TPS profiler validation and data-driven final balancing require follow-on production work, not generic TODO-free claims.
- Avoid redoing the same class mechanics from scratch in a new chat. Current GitHub `main` + project documents + actual source overrule this narrative snapshot.

---

## 2026-11-15 — Puppeteer blade / launcher / shield first operational roles

- Preserved the single dedicated puppet workbench, unique owner/puppet UUIDs, immutable paid material contribution ledger, real deployed entities, attack recovery, 1.0–3.0-body collision sizing and existing mental-dominator state.
- **All three initial action devices can now be crafted** on the light frame with the basic neutral core: blade, launcher, and shield. The workshop's assembly view cycles these weapon choices, displaying server-calculated item bills and affordability; every request is revalidated on the server against selected device, profession, workbench range, inventory and stored class state. Blade uses the existing first-recipe contract; launcher/shield material quantities are adjustable design candidates (not independently user-approved balance).
- The dedicated marionette AI now has three actual server roles:
  - **Blade** approaches and melee attacks with size/frame/core-derived range, damage and interval.
  - **Launcher** retreats if too close, holds an intermediate line-of-sight range and shoots server-spawned, non-pickup physical arrows; the projectile's owner/damage is the puppet rather than client-trusted targeting or infinite collectable ammunition.
  - **Shield** physically intercepts the line from attacker to owner and counterattacks nearby enemies. One nearby shield may reduce owner or teammate damage only when its active body is on the incoming segment; shields do not stack into a global invulnerability aura.
- Added authoritative projectile/puppet damage filtering: current owner and scoreboard allies, allied puppet owners, and friendly Mental Dominator controlled creatures do not take puppet-origin damage; incoming enemy damage on puppets accounts for core mitigation, and heavy-frame knockback resistance is applied as an actual entity attribute. Armor and directional shield coverage are not unconditional immunities.
- Original puppet model now exposes a distinct attached blade, launcher and shielding plate with corresponding held poses; heavier frame gains a visible torso brace. Role geometry uses one common articulated mannequin and avoids spawning extra decoration entities.
- Added JVM verifier cases covering three distinct paid material bills, server blueprint NBT representation for launcher/shield, and distinct attack interval/range for ranged/guard roles. Asset verifier requires the new translated weapon selection text.
- **Known incomplete:** weapon module replacement on an existing ID (with an intact returned old part), crafting advanced balanced/heavy frames, specialized swift/stable/output cores, all three Puppeteer active abilities, polished 3D workshop preview, silk string geometry from player to puppet, live damage interception tests and multiplayer/renderer playtests remain. Do **not** call Puppeteer complete merely because its three initial weapon variants exist.
- **Validation:** first integration commit `a9cc61fa225439c447b98a47082c5920380d7994` failed Java compile because a concurrent source merge replaced the new `PuppetEntity` AI/accessors with its previous version. Fixed without deleting functionality in `ce7c21216b94e6426980aacb1f2febe8632514ee`. [GitHub Actions #43711265404](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43711265404) **SUCCESS**. `verifyPuppetAssets` PASS; `verifyPuppeteerFoundation` PASS (three paid weapons, 27 numeric roles, CAS/refunds, save). **BUILD VERIFIED / JAR PRODUCED**, deliverables artifact `14160800421`. In-game role AI, model readability, damage interception, other mod compatibility and multiplayer **NOT TESTED**; no user playtest requested.

---

## 2026-11-15 — Puppeteer one-station maintenance and physical growth

### User-facing game loop added
- The existing puppet workbench now has **four operations in one screen**: initial assembly, full workshop repair, stepwise body expansion, and permanent material dismantle. The screen lists authentic owner-held marionettes from inventory and displays **server-calculated** repair/expansion quotes or dismantle returns before the player confirms an action.
- Each non-assembly action includes actual inventory slot + puppet UUID + expected revision; **none are trusted by the server**. After checking workshop position, current class, combat lock, exclusive registry record, matching inventory snapshot, location and material availability, the server performs one compare-and-swap entry transition and consumes/upgrades or retires the single item.
- Normal and broken puppets may be repaired with documented wood-frame materials; repair expense depends on missing HP, physical frame size, and the existing `material_use` passive. This is a *tunable recipe candidate*, not a newly user-approved fixed balance. Broken puppets return to STORED with the same UUID; full repair restores HP but preserves the attack recovery timer and paid upgrade ledger. Spent repair materials **never increase the dismantle refund ledger**.
- Existing light-frame puppets may grow from 1.0 to 3.0 blocks, one size option at a time, with the **exact incremental raw material cost** in `classes/PUPPET_SCALE_AND_WORKBENCH.md`. The old body, ownership, HP ratio and attack recovery are preserved while added structure is booked exactly once. No shrink or size-based refunds are silently invented.
- Permanent dismantle uses the existing 75% normal / 45% broken **candidate** rates, bounded by the one real material contribution ledger and the existing material-use skill. Item is retired first; any stack that cannot fit the inventory drops at the workbench position rather than vanishing. Replayed/stale/foreign requests cannot mint additional outputs.
- A physical `EntityDimensions` change now matches the synced 1.0–3.0-block size and model scaling. Larger marionettes must fit through actual corridors; navigation/animation quality is still awaiting client playtest.

### Automatic verification
- Extended `PuppeteerFoundationVerifier` to cover repair quotes, passive discounts, 1.5→3.0 raw material ledger growth, HP/cooldown retention, stored repair and revision CAS, foreign/replayed mutation rejection, one-way dismantle, broken-puppet recovery, and bounded salvage.
- Extended `verify_puppet_assets.py` for repair/expansion/dismantle UI translations.
- GitHub Actions [Build anomalous-classes #43709842268](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43709842268) **SUCCESS** on code commit `2b864a9b21e5e93ac77c0fa7917ea060182ff0fc`; 24-second clean build includes `verifyPuppetAssets` PASS and extended `verifyPuppeteerFoundation` PASS (repair, expansion, refunds, broken recovery, save, anti-duplication). JAR artifact: `anomalous-classes-0.1.0-alpha.1-deliverables` ID `14160520295`. The earlier `0f61f92` attempt failed because `LivingEntity.getDimensions(Pose)` is final in Minecraft 1.21.1; fixed via the supported protected `getDefaultDimensions(Pose)` override. **BUILD VERIFIED / JAR PRODUCED; CLIENT PLAYTEST / MULTIPLAYER = NOT TESTED.**

### Still open under the original class plan
- Frame/device/core replacement including returning intact old part items, the remaining blade/launcher/shield distinct AI and animation, three direct active skills, real strings from controller to joints, richer model/art, workshop 3D preview, sizes for non-wood frames, shrink cost/refunds, and collision-friendly formation behavior. **Not class-complete; no user playtest requested.**

---

## 2026-11-15 — Puppeteer first in-world gameplay slice

Current source-of-truth: `projects/anomalous-classes/` at `main`, with original first marionette blueprint from `classes/PUPPET_CRAFTING_ECONOMY.md`, combat/size roles from `PUPPET_COMBAT_MATRIX.md` and `PUPPET_SCALE_AND_WORKBENCH.md`, equipment progression from `MARIONETTE_CONTROL_BAR.md`, no-cooldown R priority target from D09 and class-change recovery from `CLASS_SWITCH_ORIGINAL_STATE_POLICY_V2.md`.

### Player-facing implementation present
- Registered a dedicated persistent `marionette` `PathfinderMob` subclass, with its own articulated geometric model, original pixel texture, generated item icon, proper entity renderer and attributes (not a vanilla zombie/armor stand surrogate).
- Added a placeable puppet workbench block and legal 3×3 workbench crafting recipe. Opening it uses a purpose-specific screen in the existing `MenuUi` visual language: readable starter bill, craft confirmation and server-returned availability/result. The server consumes exact canonical starter resources and produces a uniquely registered marionette item.
- An authentic crafted item carries a versioned `PuppetBlueprint` plus registry revision through `DataComponents.CUSTOM_DATA`. Placing it checks owner, previous record, slot limit, available space, dimension, world border and real collision. The only entity created uses that original UUID; the item is consumed once. Forged, stale, duplicated or foreign items cannot redeploy.
- First assembled light-frame/blade/basic-core puppet follows owner without forced teleport, searches nearby hostile monsters on a throttled cadence and auto-attacks with server-authoritative distance, sight, attack interval and damage. Clicking R is a zero-cost/cooldown target command; repeated commands do not reset swing recovery. Companion combat marks the owner combat-locked for class changes/recalls.
- Right-click recall checks owner, safe interaction radius, combat restriction, free inventory capacity and authoritative entity revision. The existing unique blueprint receives a new revision with preserved HP ratio and attack cooldown; death yields one broken physical item instead of free resurrection. Damage/unload syncs last known state; changing away from Puppeteer atomically recalls deployed and unloaded puppets as items if space permits, while stale entities self-discard on loading.
- Added automatic visual/recipe/translation static checks to `check` alongside the previous 27-combination/identity fixtures.

### Completion boundary
- **Only the initial light/blade/basic 1.5-block puppet is assembled and fights.** Existing 27 role calculations are present but the other weapons/cores, modular customization and exact 1.0–3.0 collision dimensions are NOT yet player-selectable/executable.
- Workbench currently supports the **starter assembly** screen only. Resize/refit, repair and dismantle preview/confirmation are still missing. Launcher projectile AI, shield intercept AI, the three Puppeteer combat actives, string-to-owner VFX, native animation fidelity, and post-respawn asset recovery need dedicated implementation. No claims of full class completion.
- Client visuals and game feel have not been inspected in Minecraft; build is not equivalent to playtest. Multi-client gameplay and remote unload/rejoin behavior remain **NOT TESTED**.

### Verification
- The first commit `7f5657a9102fbfa818f4273d7aa3aa231adbf976` failed one Java static compile check (incompatible Monster/PuppetEntity comparison).
- Correction plus gameplay improvements commit `fc2f1b7a4aa399fcd706dd1b7b1b194bdd161186` passed [Actions #43707583059](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43707583059): **BUILD VERIFIED / JAR PRODUCED**, not yet Minecraft-playtested.
- Added explicit workbench confirmation UI and asset verifier in checkpoint `a764c5b3f0bd233e791fc627bb4d88c2cc04c882`. [GitHub Actions #43708192243](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43708192243) **SUCCESS** (3m04s): `verifyPuppetAssets` PASS for original PNGs, recipe/loot/model assets and localization; `verifyPuppeteerFoundation` PASS for construction, state and anti-duplication fixtures; **BUILD VERIFIED / JAR PRODUCED** (deliverables artifact ID `14159177142`). Actual Minecraft client and multi-client play are **NOT TESTED**.

---

## 2026-11-15 — Puppeteer construction and identity foundation

The current user-directed development batch moves from Mental Dominator to Puppeteer. Source-of-truth references: `classes/PUPPETEER.md`, `PUPPET_COMBAT_MATRIX.md`, `PUPPET_SCALE_AND_WORKBENCH.md`, `PUPPET_CRAFTING_ECONOMY.md`, `PUPPET_ACTIVES_AND_GROWTH.md`, `PUPPET_SKILL_TREE.md`, `MARIONETTE_CONTROL_BAR.md`, D09/D11.

- Added server-side `PuppetBlueprint`: immutable identity/owner, 3 frames × 3 weapon devices × basic/3 specialized cores, independent 1.0–3.0 body heights, health ratio, next attack recovery, canonical actual-material ledger, versioned NBT validation and save/load.
- Added `PuppeteerRules`: size/frame/device/core tradeoffs, remapped graph passives, gentle class-level scaling and class-only control-bar stat/slot bonuses. Highest control bar correctly provides **+5 active slots** and **+40% attack/HP** without changing range/attack speed.
- Added `PuppetEconomy`: verified documented first light-frame+blade+basic-core raw input baseline and all five documented frame sizes. Expansion only spends the positive delta. Refunding is strictly bounded by actual recorded contributions, with lower returns on a broken puppet.
- Added `PuppetRegistrySavedData`: one world-owned identity record with monotonic revisions across **STORED -> DEPLOYED -> STORED/BROKEN -> RETIRED**. A replayed item revision, wrong owner or repeated dismantle cannot mint a second valid asset. Unloaded deployed records still occupy a slot; no forced chunks.
- Added JVM fixture `verifyPuppeteerFoundation` and attached it to `check`. The fixture covers canonical ingredient totals, all 27 specialized frame/device/core combinations, five size options, equipment isolation, body height stat effects, refund limits, NBT roundtrip, expired revisions, foreign owner attempts, damaged recalls and retired assets across server save/load.
- **Important implementation boundary:** actual `PuppetEntity`, dedicated renderer/strings, puppet part item registrations, puppet workbench menu, direct R target-command, three direct abilities and server-authoritative workshop inventory transactions are **NOT IMPLEMENTED** by this foundation. No dummy vanilla mob, no fake crafting or developer-only player UI has been added. Continue those as a single player-facing production slice rather than asking for repeated playtests.
- **Verification:** [Build anomalous-classes #43700294737](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43700294737) **SUCCESS**, including `verifyPuppeteerFoundation` output: `PASS: puppet 27 roles, 5 sizes, gear slots, NBT data, material costs/refunds and anti-duplication lifecycle`. Deliverables artifact `14156018417` was generated. **BUILD VERIFIED / JAR PRODUCED** for foundation; **PUPPET GAMEPLAY NOT YET IMPLEMENTED / CLIENT PLAYTEST NOT RUN / MULTIPLAYER NOT TESTED**.

---

## 2026-11-15 — Mental Dominator direct-combat skill integration

- Added four server-authoritative direct skills after the existing Mental Intrusion hold-to-capture loop: Mental Shock (damage + short interruption), Self-Attack Suggestion (creature's own attack-source self-damage), Mental Overload (temporary +30% attack / +15% movement speed to an owned creature with +50% upkeep while active), and area Consciousness Seal (threat-scaled temporary AI interruption).
- Four remappable in-game key mappings (Z/X/C/V) send ability IDs, not targets, stats or costs. Server validates class, aim, entity ownership, safe target, psychic resource, cooldown and active intrusion; rejected casts have no resource cost. Existing R hold-to-intrude remains unchanged.
- Added configurable psychic cost/cooldown/duration/radius/damage values to the existing world server config. Hooked existing purchased passives: Shock Echo, Suggestion Depth, Overload Duration, and Containment Expansion. Existing equipment modifiers, passive tree and class ownership are preserved.
- Timed statuses clean up on expiry, unload/death, class-controlled mob release and server session changes. A persistent temporary-stun marker is removed at entity join after unexpected restart; overload uses transient attributes rather than permanently altering entity stats.
- Damage multiplier applies once in LivingDamageEvent.Pre for both melee and projectile damage sources; the speed attribute remains transient. PathfinderMob-based creatures from compatible mod namespaces are no longer blanket-denied capture, while non-Pathfinder bosses remain unsupported until a safe adapter is implemented.
- This is a **combat implementation increment**, not proof of all-class completeness. External entity-specific animation/AI compatibility, full visual fidelity, PvP-specific player CC, physical player controls, genuine playfeel and multiplayer require later verification. No player playtest requested for this patch.
- **Verification:** GitHub Actions [Build anomalous-classes #43698474566](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43698474566) **PASS**, then [#43698759086](https://github.com/q93503128-a11y/minecraft-java-mod-builds/actions/runs/43698759086) **PASS** after compatible-mod capture and ranged overload changes. Final implementation commit: `49a3ab001dab0caa1725a3f0a7652fd178109e39`. Final JAR artifact: `anomalous-classes-0.1.0-alpha.1-deliverables` (ID `14155915518`). **BUILD VERIFIED / JAR PRODUCED; PLAYTESTED / MULTIPLAYER TESTED = NO.**

---

## 2026-11-15 — In-game focus-slot feedback: hover effects and recipe discovery

- User screenshots in Minecraft 1.21.1 NeoForge confirm the inventory focus slot renders without visible overlap, a Mental Dominator focus appears in the slot, and the standard shaped recipe produces an item. Cursor/swap/Shift-click integrity, J/M navigation, multiplayer, and re-login are separate runtime checks.
- Added hover details to the existing 30 focus item definitions. For Mental Dominator, the actual implemented max-psyche/upkeep/intrusion modifiers come directly from server rule constants. The other five classes show identity, grade and slot instructions, without misrepresenting their not-yet-wired combat modifiers as active.
- Added 30 hidden vanilla recipe advancements: each base recipe unlocks from a representative ingredient; higher grades unlock on acquiring the preceding focus. The generator retains the same 30 shaped recipe IDs, layouts, quantities and result items, and the verifier checks all 30 advancements/recipe pairs.
- **Validation at authoring:** reviewed source and added deterministic parity assertions; **local Java build NOT RUN / CI result pending / generated JAR NOT PRODUCED in this change / Minecraft gameplay NOT RETESTED**.

---

## 2026-11-14 — Focus slot diagnosis, skill-tree return, and UI polish

### Scope and findings

- Started from fetched `origin/main` `408359f28750f7c0df85b2b7481ff9761a88d119`; changed only client UI/navigation, focus item textures/art tooling, translations, and this report.
- The available `run/client/logs/latest.log` is a `forgeclientdev` session started before the previous local JAR was produced. It does not identify the packaged JAR used by the user's screenshot. Mixin 0.8.7 initialization is present, but there are no class-specific apply/failure lines for the focus-slot mixins. The exact screenshot runtime cause therefore remains unproven; see [static diagnosis](ui/reviews/2026-11-14/UI_FOLLOWUP_STATIC_REVIEW.md).
- Current package verification confirms both focus-slot mixin classes, the Mixin JSON and NeoForge `[[mixins]]` registration. The static slot geometry check passes; no UI coordinate or server-slot change was made without evidence of overlap.
- Skill-tree Esc/back now returns to the world for a direct `J` entry and to the profile for a profile entry. The client-only one-shot route expires on disconnect or after 200 ticks and rejects a response if its originating screen is no longer current.
- Redesigned all 30 focus item tier textures using existing class glyphs and tier-specific silhouettes. Item IDs, models, recipes, effects, storage, and server behavior were not changed. The static side-by-side review is [class_focus_tiers_comparison.png](ui/reviews/2026-11-14/class_focus_tiers_comparison.png).
- Mental Dominator resource values now sit in three aligned inset summary tiles. Existing list/detail data, server actions, codex, focus access, and class change remain connected; the outer frame is unchanged.

### Verification

| Check | Result |
|---|---|
| Java / Gradle | OpenJDK 21.0.10 / Gradle 8.8 |
| `./gradlew.bat clean build --console plain --stacktrace` | **PASS** — 16 tasks, including tests and project verification tasks |
| Focus registry / recipe parity | **PASS** — 30 item IDs, 30 shaped recipe definitions, six classes × five tiers |
| Focus screen layout | **PASS** — 12 aspect-ratio / GUI-scale viewports |
| Class-management layout | **PASS** — 18 contexts / viewports |
| Focus slot UI | **PASS (STATIC)** — slot 46 geometry, preview clearance, marker texture, KO/EN strings, nine viewports |
| Mental Dominator layout | **PASS (STATIC)** — 24 viewports |
| Profile / skill-tree regression | **PASS (STATIC)** — 581 nodes, six 900-SP trees, KO/EN and 18 viewport cases |
| Focus art | **PASS (STATIC)** — 30 generated 16×16 textures; each class has five pixel-distinct tier variants |
| JAR verification | **PASS** — 31,814,581 bytes, 110 classes, 30 focus textures, both mixin classes/config/metadata, no duplicate ZIP entries |
| `git diff --check` | **PASS** — only existing LF/CRLF normalization notices |
| `runClient` / actual screen inspection | **NOT RUN** — no CUA; user performs Minecraft visual and interaction review |
| Datagen / GameTest / dedicated server / multiplayer | **NOT RUN** |

Two existing compiler removal warnings for `EventBusSubscriber.bus()` / `Bus` and the Gradle 9 compatibility deprecation notice remain. The older development log separately contains focus recipe parse errors involving `.` as an undefined pattern symbol; recipes were out of scope and were not edited.

### Artifact

- Build JAR: `build/libs/anomalous-classes-0.1.0-alpha.1.jar`
- Size: `31,814,581` bytes
- SHA-256: `695B0AD678A2F338AF4C14835CB5D4AA22813A1AE8752136FCABE144FF8A83E8`
- Static review: `ui/reviews/2026-11-14/UI_FOLLOWUP_STATIC_REVIEW.md`
- Minecraft client / CLIENT TESTED / PLAYTESTED / MULTIPLAYER TESTED: **NOT RUN**

---

## 2026-11-12 — Common focus items, recipes, and slot foundation

### Baseline and scope

- Fetched `origin/main` at the start. Baseline: `51e0de6ef8dbb9ee1fe1de5260849d0ab6199355`; work remains on `main`.
- Scope: the first functional backend slice after the overview hub. This does **not** complete the six class-specific management systems.
- Existing profile, graph tree, class change flow, M/J/U mappings, combat checks, and outer menu frame were preserved.

### Implemented

- Registered 30 stable focus item IDs (six classes × five grades), with item models/textures derived from existing class glyphs and grade markers. No outside artwork was added.
- Added one server-owned focus slot to the existing player profile `SavedData` (schema 4). Old records without the field load with an empty slot; the item identity is stable across restarts. Death follows `keepInventory` and drops the slot item when that rule is off.
- Added server-validated equip/unequip requests. Equipping requires the matching current-class item in the player's inventory; replacement returns the old item into the consumed item's inventory slot; unequip requires a free slot. Revision checks reject stale/duplicate requests.
- Added 30 actual `minecraft:crafting_shaped` recipes from `data/focus_recipes.json`. The recipe viewer reads that same catalog, including each 3×3 pattern, repeated ingredient counts, the previous grade in the center, and the Pact incomprehensible-grade totem/heart alternative.
- Added a compact focus recipe/equipment screen reachable from the class-management overview. Korean and English labels are included. The grade selector, ingredient/result hover tooltips, inventory count, equip, unequip, and server result states are wired.
- Kept the two-column recipe/details body centered and height-limited on larger screens. On the compact 320×180 logical viewport, the alternative-material control, equipped-slot summary, inventory count, and response line occupy separate measured rows without running into the footer buttons.
- Added a 30-icon contact sheet from the shipped 16×16 textures: [class_focus_item_icons_contact_sheet.png](ui/reviews/2026-11-12/class_focus_item_icons_contact_sheet.png). It is an asset review image, not an in-game screenshot.
- Visually inspected the contact sheet: all six class glyphs remain distinct and grade pips form a clear 1–5 progression when enlarged. Native 16px legibility still needs the user’s Minecraft review.

### Explicit remaining work

- Focus items currently have **no class-specific effects**. Existing design effects require missing class backends (dominated mobs, puppets, hosts, barriers, contracts, or swarm entities); the UI does not claim that equipping a focus applies those bonuses.
- Mental dominator, puppeteer, parasite, barrier, pact, and swarm management actions and persistent domain state are still unimplemented. In particular, user-created swarm tactics remain unimplemented; no default presets were added.
- No focus effect tooltip/stat rows or fake management actions were added. The current `main` Java source contains no controlled-mob, puppet, host, barrier, pact-contract, or swarm entity/domain runtime to connect. The next units therefore need to implement those authoritative systems from their class plans before their management views can show live state; do not extend this screen with empty controls or sample data.

### Verification

| Check | Result |
|---|---|
| `java -version` / Gradle | OpenJDK 21.0.10 / Gradle 8.8 |
| `.\gradlew.bat clean build --console plain --stacktrace` | **PASS** — all 13 tasks; `check` included |
| Focus recipe/assets parity | **PASS** — 30 registered textures/models and 30 shaped recipe outputs/patterns; Pact alternative and previous-grade-center checks |
| Focus screen layout | **PASS** — 12 logical viewport cases across 16:9, 16:10, 4:3, compact 16:9 and GUI Scale 2–4; recipe grid, arrow/result, panels and buttons remain in bounds and non-overlapping |
| Management layout | **PASS** — 9 viewport/scale cases |
| Existing graph/runtime regression | **PASS** — 581 nodes, six 900-SP graphs, legacy migration and SP conservation, focus-slot NBT round trip, old-save default, all 30 item identities |
| Existing profile/tree static verifier | **PASS** — Korean/English and 18 prior viewport cases |
| JAR verification | **PASS** — 31,745,646 bytes, 83 compiled classes; required class assets, 30 focus item models/textures and all 30 shaped recipes verified; no duplicate entries |
| `git diff --check` | **PASS** — Git emitted only existing LF/CRLF normalization notices |
| Compiler warnings | Two existing `EventBusSubscriber.bus()`/`Bus` removal warnings in `ClientModEvents.java`; Gradle 9 compatibility deprecation notice |
| Development client | **RUNNING** — checked for an existing project `runClient` first, found none, then started `.\gradlew.bat runClient`. The log shows NeoForge 21.1.244, this mod discovered, resource reload, and graphics/audio initialization; the process remains open. |
| Datagen / GameTest / dedicated server / multiplayer | **NOT RUN** |
| Actual screen open, click, or Minecraft visual inspection | **NOT TESTED** — no screen was opened and no CUA was used. The user should open the focus screen for final visual/click review. |

### Artifact

- Build JAR: `build/libs/anomalous-classes-0.1.0-alpha.1.jar`
- User deliverable: `artifacts/anomalous-classes-0.1.0-alpha.1.jar`
- SHA-256: `91450e4277d267019e0e9a428f3f93c4849fb4899f8f960a097741e54bd2b732`
- Sanitized logs: `artifacts/raw-logs.zip`
- GitHub push result and final `main` SHA are in the completion summary.

---

Date: 2026-11-08

Project: `anomalous-classes` · `0.1.0-alpha.1`

Minecraft: 1.21.1 · NeoForge 21.1.244 · Java 21

## Source baseline

- Fetched GitHub `main` at the start of this follow-up. Local `main` and `origin/main` matched at `fc1350833b67229c5f6d98633660cb59f07f459e`.
- Only `projects/anomalous-classes/` was changed. The pre-existing untracked `projects/turnbound/` was left untouched.
- Scope was limited to side-preview names, held-class text placement, static text/layout review, build artifacts, and this report. Class artwork, icons, colors, card proportions, selection behavior, server state, and click handling were preserved.

## Build result

**BUILD PASS.** Java 21.0.10 and Gradle 8.8 completed `./gradlew.bat clean build` successfully. The first attempt placed its log inside `build/`, so Gradle's `clean` could not delete that open log; the same build then passed with its log outside the build directory.

| Check | Result |
|---|---|
| `java -version` | OpenJDK 21.0.10 |
| `./gradlew.bat --version` | Gradle 8.8, Java 21.0.10 |
| `./gradlew.bat clean build` | **PASS** — 5 tasks executed; no test sources configured |
| Static layout verifier | **PASS** — all 9 aspect-ratio / GUI-scale combinations |
| JAR verifier | **PASS** — 2,120,557 bytes; 27 compiled classes; required loader metadata/resources present; no duplicate ZIP entries |
| SHA-256 | `e4f457c22e2927903ba2af5ff5c7d1aba0aef79586751bc625c13c0e92581fe9` |

Deliverables:

- `artifacts/anomalous-classes-0.1.0-alpha.1.jar`
- `artifacts/anomalous-classes-0.1.0-alpha.1.jar.sha256`
- `artifacts/raw-logs.zip` (earlier sanitized logs plus this build, layout matrix, JAR verification, and client startup logs)
- `ui/reviews/2026-11-08/STATIC_LAYOUT_REVIEW.md` and refreshed Korean/English static previews

The build retains two existing removal/deprecation warnings for `EventBusSubscriber.bus()` and `EventBusSubscriber.Bus` in `client/ClientModEvents.java:12`. They are unrelated to this UI change.

## UI and runtime checks

- **TEXT PLACEMENT — STATIC REVIEW PASS:** Side-preview names are omitted while their class thumbnails remain. Compact layouts no longer draw the held-class sentence beneath the tabs. The existing bottom clearance remains reserved for the hotbar area. The wide-layout held panel stays in its existing lower-right position; each held name is measured with the active Minecraft `font.width()` and appears as one whole line only when its full width and line height fit its box. Otherwise that name is omitted.
- **STATIC LAYOUT — PASS:** Checked 16:9, 16:10, and 4:3 at GUI Scale 2, 3, and 4. The verifier checks screen/card/button/tab bounds, tab spacing, click/render action geometry, transition offsets, held-name text rows, and the compact footer's 20px bottom safe area. Korean and English static preview images were refreshed. They use Java2D and are not Minecraft screenshots.
- **Minecraft client — RUNNING:** No Java/Minecraft client was active before launch. Started this project's `runClient` after the successful build; one Minecraft client process remains running. Its log records mod discovery, the `anomalousclasses` resource reload, and OpenAL initialization.
- **CLASS SELECTION SCREEN — NOT OPENED / CLIENT TESTED — NOT RUN:** No CUA or in-game interaction was used. The client is left at its startup screen; the user should open a world and inspect the initial selection screen or press `K` / run `/class`.
- Datagen: **NOT CONFIGURED / NOT RUN**.
- GameTest: **NOT CONFIGURED / NOT RUN**.
- Dedicated server smoke boot: **NOT RUN**; outside this UI-only change.
- Gameplay, combat, balance, progression, and AI: **NOT RUN** and outside scope.

## GitHub main

Per repository policy, this change is committed directly to `main` without creating a branch or PR.

## 2026-11-09 — Profile, skill tree, and class-management frame

### Baseline and scope

- Fetched `origin/main` before editing. Local `main` and fetched `origin/main` both pointed to `b7699d39522979fb44176eca47cf9ec9081ede85` (`Fix class selection text placement`).
- Changes are limited to `projects/anomalous-classes/`; the pre-existing untracked `projects/turnbound/` was left untouched.
- The existing class-selection screen, class selection/change flow, server-owned profile, and prior UI artwork were retained.

### Implemented

- `M` opens the server-backed profile. The key mapping is rebindable in Minecraft Controls.
- Profile shows current class art/icon, class level, stored experience, current SP, and the server player's current max health, attack damage, movement speed, and armor. It has only the two requested navigation buttons.
- The skill tree presents the canonical nodes, ranks, groupings, breakpoints, icons, and cost arrays for all six classes. One-rank, next-breakpoint, max-affordable investment, insufficient-SP/max-rank responses, and free respec are processed by the server. Respec is rejected during combat; ranks and SP are stored per class in the existing SavedData.
- The class-management screen contains the common frame, current class identity, profile return, empty central area, and a small class-change action that reuses the existing selection screen.
- Added an OP level-2-only `/class test grant-levels <amount>` command to exercise level/SP screens. No ordinary XP reward path was invented.
- Reused existing class card art and icons plus vanilla item icons. No class art was replaced and no third-party assets or new libraries were added.

### Build and static verification

| Check | Result |
|---|---|
| Java / Gradle | Java 21.0.10 / Gradle 8.8 |
| `./gradlew.bat clean build` | **PASS**; `test` is `NO-SOURCE` |
| Profile/tree static verifier | **PASS**; canonical node names/order/max ranks, bilingual keys, purchase boundaries, and 9 layout cases |
| JAR verifier | **PASS**; 2,187,404 bytes, 48 classes, loader metadata/assets/data present, cost model packaged, no duplicate ZIP entries |
| SHA-256 | `2f23427468032bf1016c2ff904c90606e2b64c85d873205d7a10ba9bf364bb11` |
| Datagen / GameTest / dedicated server | **NOT RUN**; no project datagen or GameTest source is configured |
| Minecraft UI interaction | **NOT RUN**; CUA was not used |

The package is at `build/libs/anomalous-classes-0.1.0-alpha.1.jar`; the checksum is beside it as `.jar.sha256`. Static layout notes are in `ui/reviews/2026-11-09/PROFILE_SKILLTREE_STATIC_REVIEW.md`.

### Runtime and remaining boundaries

- **CLIENT RUNNING:** `runClient` launched after the successful build; mod discovery, `mod/anomalousclasses` resource reload, and OpenAL initialization appeared in the launch output. The client remains running; no in-world screen was opened or interacted with.
- **CLIENT TESTED: NOT RUN.** The user should enter a world, press `M`, inspect Profile → Skill Tree and Profile → Class Management, and verify input/readability. For SP checks, an operator can use `/class test grant-levels <amount>`.
- The project has no RPG XP acquisition path or approved XP threshold curve. The profile shows stored XP only and does not draw a made-up progress bar.
- Skill investment and storage are implemented; passive combat effects are not. No gameplay, combat, balance, or AI review was performed.
- Existing `EventBusSubscriber.bus()` removal warnings remain in `ClientModEvents.java:14`.
- The existing GitHub Actions workflow uploads the built JAR, checksum, report, and raw CI log bundle on a successful `main` build.

## 2026-11-09 — Profile and skill-tree visual quality follow-up

### Baseline and scope

- Fetched `origin/main` before continuing. Local `main` and fetched `origin/main` both matched `f1c1fb8d5e7230d790f137ab103ebeaf1b836cce` (`anomalous-classes: remove K class selection shortcut`). That change remains intact; no K class-selection mapping or behavior was restored.
- Only `projects/anomalous-classes/` was changed. The pre-existing untracked `projects/turnbound/` remains untouched.
- The existing server-owned profile, class-specific skill data, SP transactions, reset restriction, class selection/change flow, and M key profile action were preserved. No gameplay, combat, or balance code was changed.
- The baseline build exposed a missing `org.lwjgl.glfw.GLFW` import in the existing M key mapping. Adding that import preserves the M mapping while allowing the existing key registration to compile.

### Visual work

- Profile, skill tree, and class management now share authored frame, blank title-plaque, and surface textures with button, node-state, connection, and rank-progress atlases. The six class-specific 4×4 skill icon atlases are separate runtime PNG assets, keyed by canonical node order. Sources and processing are documented in `THIRD_PARTY_ASSETS.md`; no external art, fonts, paid assets, or library dependency was introduced.
- Profile retains the large class illustration, server-stored level/experience/SP, and the four server-reported attributes. Navigation controls are compact. No XP progress bar was invented.
- The tree uses the canonical six skill catalogs, current/max rank, next-rank cost, next breakpoint/cost, per-class icons, and distinct uninvested/invested/selected/hover states. Lines express the existing tree relationships without adding prerequisites. The internal passive-effect status banner was removed; skill investment remains stored but passive combat effects remain unimplemented.
- Class management keeps its intentionally empty central area and only the common frame, current class identity, profile return, and class-change action.
- A comparison and limitation record is in `ui/reviews/2026-11-09/PROFILE_SKILLTREE_VISUAL_REVIEW.md`. Actual Minecraft profile/tree screenshots were not available for this pass; no in-game screenshot comparison is claimed.

### Build and static verification

| Check | Result |
|---|---|
| Java / Gradle | Java 21.0.10 / Gradle 8.8 |
| `./gradlew.bat --console=plain clean build` | **PASS** — 6 tasks executed; `test` is `NO-SOURCE` |
| Profile/skill-tree static verifier | **PASS** — canonical trees, bilingual labels, and all 9 aspect-ratio / GUI-scale cases |
| JAR verifier | **PASS** — 9,378,884 bytes; 48 classes; metadata, assets, data, all new UI texture atlases, and duplicate-entry checks passed |
| SHA-256 | `e1015912b916304ccf88615fa731e9d7bf7cc33035a3e73e55d078d46744eac8` |
| Datagen / GameTest / dedicated server | **NOT RUN** — no configured datagen or GameTest source; outside this UI-only change |
| Minecraft screen interaction | **NOT RUN** — CUA was not used |

Deliverables:

- `artifacts/anomalous-classes-0.1.0-alpha.1.jar`
- `artifacts/anomalous-classes-0.1.0-alpha.1.jar.sha256`
- `artifacts/raw-logs.zip` (sanitized build, static-layout, and JAR-verifier logs)

The existing `ClientModEvents.java:14` `EventBusSubscriber.bus()` removal warnings remain. `tools/verify_profile_skilltree.py` uses conservative Korean/English width estimates for group labels; actual Minecraft glyph widths and texture sampling require in-game review.

### Runtime review boundary

- No matching Minecraft client was running before launch. The updated `runClient` now remains active in a responsive window titled `Minecraft NeoForge* 1.21.1`; its log confirms `anomalousclasses` resources were loaded and OpenAL initialized.
- **CLIENT TESTED: NOT RUN.** The client has not been used to open or interact with these screens. After launch, the user should enter a world, press `M`, then inspect Profile → Skill Tree and Profile → Class Management at the requested GUI scales and aspect ratios.
- **CLIENT RUNNING:** yes. The client remains open at the startup/title screen. No world or UI screen was opened because live client interaction is outside this review and CUA was not used.
- The approved concept images guided the composition and visual language, but the resulting textures are not a pixel-perfect copy. Further ornament and glyph treatment cannot be confirmed without the user's actual Minecraft screen review.

---

# Build and Runtime Report — 2026-11-10

## Build target

- Project: `projects/anomalous-classes/`
- Base GitHub `main`: `5732427fea2ae0fd295618c0ffc84b1e292c53e5`
- Minecraft: 1.21.1
- NeoForge: 21.1.244
- Java: OpenJDK 21.0.10
- Gradle wrapper: 8.8
- Mod version: 0.1.0-alpha.1

## Implementation summary

- Replaced the old small category grid with the six full graph maps. All 581 purchasable nodes are loaded from the graph data: 94 mental dominator, 101 puppeteer, 108 parasite morpher, 102 barrier caster, 86 pact caster, and 90 swarm caster. Each class totals 900 SP.
- Added separate class-map background art and 61 runtime icon files (57 class-specific passive icons plus four shared stat icons). Live graph lines, node states, text, tooltips, and buttons render separately from the artwork.
- Added pan, pointer-centered wheel zoom, bounded camera movement, transformed hit testing, drag/click separation, viewport culling, and edge-clamped hover cards.
- The server validates class, revision, node, purchase path, prerequisites, ownership, and SP. Noncombat reset is free and returns the purchased-node cost.
- Legacy per-class rank arrays migrate to fully purchased stages. Incomplete-stage rank spend is refunded. All six class conversions are validated before a batch save; SP conservation and saved-data round trips are covered by runtime fixtures.
- Minor vanilla attribute nodes use stable modifiers for the active class. Existing major passive descriptions and stage purchases are preserved as data; major combat effects are not claimed active where this project has no combat integration.
- M profile entry and the existing class-selection flow remain. The removed K class-change shortcut was not restored.

## Verification

| Check | Result |
|---|---|
| `.\gradlew.bat --no-daemon clean build --stacktrace` | PASS — `BUILD SUCCESSFUL` |
| Java runtime catalog and graph purchase fixture | PASS — all six graphs can be purchased through the real catalog path at 900 SP |
| Migration fixtures | PASS — new, partial, complete, invalid/atomic-failure, retry, reset refund, and NBT save/load cases |
| Static tree/UI verifier | PASS — 581 nodes, six 900-SP totals, original skill/rank/milestone mapping, Korean/English keys, PNG resources |
| Viewport calculations | STATIC REVIEW PASS — 16:9, 16:10, 4:3 × GUI Scale 2, 3, 4 |
| JAR archive inspection | PASS — readable ZIP, no duplicate entries, 64 compiled classes, NeoForge metadata, graph JSON, languages, backgrounds and icons present; source/tools/docs excluded |
| Datagen / JUnit / GameTest | NOT RUN — no project datagen or JUnit tests are registered; GameTest was not launched |
| Dedicated-server smoke test | NOT RUN — `run/server/eula.txt` is absent; EULA was not accepted on the user's behalf |
| Minecraft client process | RUNNING — development client loaded NeoForge 21.1.244 and the mod resource pack; left open |
| UI screen interaction / visual review | NOT TESTED — no Minecraft UI was opened or manipulated; perform the user test below |
| Multiplayer / gameplay / balance | NOT TESTED — outside this verification run |

## JAR

- File: `anomalous-classes-0.1.0-alpha.1.jar`
- Size: 31,372,781 bytes
- SHA-256: `1a985b65ed7d433be0fc13eaab92bf21b1b9394bfd735f60b8c8edc68ebd943e`

---

# Build and Runtime Report — 2026-11-10 UI Playtest Fixes

## Baseline

- Repository: `q93503128-a11y/minecraft-java-mod-builds`
- Project: `projects/anomalous-classes/`
- Branch: `main`
- Base HEAD checked before editing: `04ef95c168baf6778f2751abc26452ac5ffe4f89`
- Minecraft 1.21.1 / NeoForge 21.1.244 / Java 21.0.10 / Gradle 8.8

## Root causes and changes

- **Missing node icons:** `SkillTreeScreen.iconTextures` was read while drawing nodes, but never populated. The screen now builds the map from the active tree's `purchaseNodes()` and each node's existing `iconPath()`. It reuses all 57 class skill textures and four shared stat textures already in the project.
- **Stage fractions:** node rendering drew `stage/maxStages` below major nodes and hover cards showed the legacy rank fraction. Those text draws and the redundant minor `0/1` rank line were removed. Stage, prerequisite, migration, and milestone fields remain intact in graph data and server code.
- **Literal translation arguments:** the new skill-tree labels used `{0}` / `{1}`, but Minecraft's `Component.translatable()` uses Java format arguments. Both locales now use `%s` (and `%%` for a literal percent); the removed stage/rank strings were also deleted. Static checks compare KO/EN argument counts and reject indexed braces.
- **Broken panel and button frames:** `drawPanel()` compressed complete 256×256 atlas cells into 6–12 px strips, while buttons compressed an entire 1024×256 state row into each control. Panel rails and center ornaments now use cropped atlas regions with adaptive corner geometry; button skins keep fixed-size end caps and stretch only the center.
- **Profile alignment and artwork:** profile content now respects a size-aware inset matching the frame, navigation buttons sit inside that inset, and the class title is vertically aligned with its icon. Existing 16:9 artwork keeps its aspect-preserving cover crop and is explicitly clipped to its assigned rectangle.
- **Background contrast:** a restrained plum tint is applied only over the skill-map viewport. The six class backdrops and all node data remain unchanged.

No icons or class illustrations were replaced. The 581 purchase nodes, six 900-SP totals, server-authoritative investment/reset, saved data, migration, pan/zoom, M profile entry, existing class-selection route, and removed K shortcut were not modified. RPG XP behavior was not added.

## Verification

| Check | Result |
|---|---|
| `.\gradlew.bat --no-daemon --console=plain clean build --stacktrace` | **PASS** — 18s, 7 tasks executed; `test` is `NO-SOURCE` |
| Runtime graph/migration fixture | **PASS** — graph catalog, legacy conversion, SP conservation, atomic failure, reset, and NBT round trip |
| Static profile/tree verifier | **PASS** — 581 nodes, six 900-SP trees, 61 icon paths, KO/EN format arguments, profile layout and tree HUD in 18 combinations |
| JAR archive verifier | **PASS** — 31,373,485 bytes, 64 classes, metadata, graph data, six backgrounds, 61 icon textures, and duplicate-entry check |
| Off-screen frame sampling preview | **STATIC REVIEW PASS** — large and compact panels plus two button states reconstructed from the same atlas source crops; this is not a Minecraft screenshot |
| Datagen / GameTest | **NOT RUN** — no configured datagen or GameTest source |
| Dedicated server | **NOT RUN** — no server EULA was accepted for this UI-only change |
| Minecraft client process | **RUNNING** — no matching client existed before launch; updated development client loaded NeoForge 21.1.244 and the mod resources |
| Minecraft UI interaction / visual inspection | **NOT TESTED** — CUA was not used; no profile or skill-tree screen was opened |
| Playtest / multiplayer | **NOT TESTED** |

The off-screen preview checks frame texture geometry only. The nine layout cases per screen are static coordinate checks, not actual Minecraft GUI-scale or font-rendering tests. The existing NeoForge `EventBusSubscriber.Bus` deprecation warnings remain; startup also emitted existing nonfatal shader and vanilla sound warnings.

## JAR

- File: `anomalous-classes-0.1.0-alpha.1.jar`
- Size: 31,373,485 bytes
- SHA-256: `2a65a53bf4e86ee153934fbeda94fe770439e8b08f2eea7ec3410e67cff005c5`
- Local deliverable folder: `Downloads/anomalous-classes-ui-playtest-fixes-2026-11-10/`
- Checksum file: `anomalous-classes-0.1.0-alpha.1.jar.sha256`

## User review

The development client is left running. Open a test world in that window, press `M`, and inspect the profile frame, title/class alignment, artwork crop, stat rows, and navigation buttons. Open **스킬 트리 / Skill Tree** and verify that node icons appear, major nodes have no stage fractions, SP strings and hover-card arguments are formatted, and the tree remains legible over each class backdrop. Check Korean and English, then repeat at GUI Scale 2, 3, and 4 in 16:9, 16:10, and 4:3 layouts. This checklist is UI review only; no combat, balance, or progression test is requested.

---

# Build and Runtime Report — Class-management overview hub — 2026-11-12

## Baseline and authorized scope

- Repository: `q93503128-a11y/minecraft-java-mod-builds`, project `projects/anomalous-classes/`, branch `main`.
- Fetched and checked `origin/main` before editing; local and remote baseline: `b3849bb671ad08f7e4d3b63da6580b9edd86ac87`.
- Checked the shared development playbook at `e022e9e4ff3947fcbd7f5b0237c5905d7c0409c7` and read the handoff ZIP's `CODEX_PROMPT.md`, `DESIGN_NOTES.md`, and all seven PNGs.
- The user selected a current-functionality management hub. Latest project code has no class-specific management backends, focus-medium item, or recipe registry/recipe data. Those features were not fabricated; the existing class-management screen is an overview and route hub only.
- No class selection, skill-tree, server persistence, save migration, outer frame, or unrelated project implementation was changed.

## Implementation

- Reworked `ClassManagementScreen` to use the six existing class illustrations/icons and the server profile snapshot: class, level, stored experience, available SP, and the actual current vanilla attributes.
- Profile, Skill Tree, and Change Class controls route through the existing request payloads and server checks. The profile and tree buttons show the existing M/J shortcuts; the smaller Change Class route reuses the server class-selection flow.
- Added `ClassManagementLayout`, with measured responsive bounds, and a verifier for 16:9, 16:10, and 4:3 at GUI Scale 2, 3, and 4.
- Preserved the shared ornamental frame and its assets. Existing profile and skill-tree screens and all six class-specific backdrops remain intact.
- Added Korean and English labels. No debug/internal text, mock management actions, default swarm tactics, or pretend focus recipe are shown.
- Added Java2D static previews based on the existing runtime class art, icon, and UI frame textures:
  - `ui/reviews/2026-11-12/class_management_mental_ko_static.png`
  - `ui/reviews/2026-11-12/class_management_mental_en_static.png`
  - `ui/reviews/2026-11-12/class_management_swarm_ko_static.png`

The previews were visually reviewed for layout balance, alignment, and clipping after an initial overly empty information panel was compacted. They are static Java2D renders, not Minecraft GPU screenshots.

## Verification

| Check | Result |
|---|---|
| Java / Gradle | OpenJDK 21.0.10 / Gradle 8.8 |
| `verifyClassManagementLayout` | **PASS** — nine screen-aspect × GUI-scale combinations |
| Existing graph/profile/resource/migration verifiers | **PASS** — 581 nodes, 900 SP per class, 61 icons, Korean/English, migration fixtures, and existing 18-viewport checks |
| Java2D static review | **RENDERED AND VISUALLY REVIEWED** — Korean/English mental-control and Korean swarm-control previews; not an in-game capture |
| `git diff --check` / resource JSON validation | **PASS** (run before commit) |
| `clean build` | **PASS** — 10 actionable tasks; final build completed successfully |
| First build attempt | **FAILED, then fixed** — the temporary verifier used the source-launcher's isolated classloader and could not load the package-private layout class. The verifier was moved onto the normal test runtime classpath; final clean build and check passed. |
| Existing compile warnings | Existing NeoForge `EventBusSubscriber.bus()` / `Bus` deprecation/removal warnings in `ClientModEvents.java`; unrelated to this change |
| JAR verification | **PASS** — 31,662,846 bytes, 69 compiled classes, loader metadata and required mod assets/data; no duplicate entries |
| Datagen / GameTest / dedicated-server / multiplayer | **NOT RUN** — none was needed for this client UI scope |
| Minecraft development client | **RUNNING** — after checking no runClient existed, started the project's normal `runClient`; Windows reports title `Minecraft NeoForge* 1.21.1` at last check. The process was left open. |
| Minecraft UI interaction / client visual test | **NOT TESTED** — no screen was opened or manipulated, and no CUA was used. |

## JAR and checksum

- JAR: `build/libs/anomalous-classes-0.1.0-alpha.1.jar`
- Size: `31,662,846` bytes
- SHA-256: `d0a279f541186a92c374cefa56111f7436faf7ac3f109027b083a407084a3716`
- Checksum sidecar: `build/libs/anomalous-classes-0.1.0-alpha.1.jar.sha256`

## User review

In the running development client, enter a world and press `U` to open the class-management overview. Verify the class art, profile values, compact button row, Korean/English labels, then open Profile, Skill Tree, and Change Class. Inspect GUI Scale 2, 3, and 4 and 16:9, 16:10, and 4:3 layouts. These checks are for screen layout and navigation only; no gameplay, combat, balance, or multiplayer review is requested. Class-specific management actions and the focus-medium recipe screen remain future work until their actual game systems are designed and implemented.

---

# Build and Runtime Report — 2026-11-11 Profile/Skill-Tree Visual Repair

## Baseline and scope

- Repository: `q93503128-a11y/minecraft-java-mod-builds`
- Project: `projects/anomalous-classes/`, branch `main`
- Fetched `origin/main` before editing; local and remote baseline: `c71dd56b0bf9b77634546480b3fa551ff81b8d84`
- Minecraft 1.21.1 / NeoForge 21.1.244 / OpenJDK 21.0.10 / Gradle 8.8
- No gameplay, graph data, server purchase/reset, save/migration, class selection, K-key behavior, or pan/zoom code was changed.

## Changes

- **Frame root cause:** the previous horizontal helper sampled a guessed 24-pixel-wide strip around atlas x=84 and stretched it across each full-width rail. Its top/bottom source Y values were also guessed. The old corner crops began at 0/624 rather than the visible corner bounds at 32/576 and clipped the actual outer curve/gem. Rails, corners, and ornaments therefore included wrong source pixels and distorted artwork. The captured frame streaks match that source/scale error. The original 768×768 RGBA atlas is unchanged; 14 verified pieces are extracted to separate PNGs and rails repeat at the corner’s source scale. Static and runtime resource paths use these pieces.
- **Profile:** labels and values are measured with the active Minecraft `Font.width()` and grouped into one centered two-column area; values are right-aligned within the value column. Existing art remains aspect-preserved and scissored to its area.
- **Skill-tree cards:** only node name, actual effect/stat gain, SP cost, and one state line remain. Repeated prerequisite names, stage counts, the passive-description prefix, and duplicate path instructions are removed. Width is capped at 160 GUI units; height follows wrapped text. The actual purchase checks remain unchanged. Locale format arguments use `%s`, with no indexed `{0}` values found by validation.
- Added `tools/render_ui_static_review.java` and five review images from the source textures/current layout. The old frame uses the pre-change UV/scale formula; the new frame uses separated crops and proportional tile scaling.

## Verification

| Check | Result |
|---|---|
| Official NeoForge Maven 21.1.244 | HTTP 200 for the official POM |
| `java -version` / `gradlew --version` | OpenJDK 21.0.10 / Gradle 8.8 |
| `gradlew --no-daemon --console=plain clean build --stacktrace` | **PASS** — 28s; 7 tasks; `test` is `NO-SOURCE` |
| Graph/runtime fixture | **PASS** — catalog, legacy migration, SP conservation, atomic failure, reset, NBT round trip |
| Static graph/UI verifier | **PASS** — 581 nodes, six 900-SP totals, 61 skill icons, KO/EN, 18 screen-ratio × GUI-scale cases |
| Static visual images | **RENDERED AND VISUALLY REVIEWED** — frame comparison, Korean/English profile, Korean/English tooltip. These are Java2D source/layout previews, not Minecraft screenshots. |
| JAR verifier | **PASS** — 31,674,627 bytes, 65 classes, loader metadata, data/assets, 14 frame pieces, 61 tree icons, no duplicate entries |
| Datagen / GameTest / dedicated server | **NOT RUN** — no UI-relevant configured datagen/GameTest; no server test was requested |
| Minecraft development client | **RUNNING** — started after confirming no client was active. Log shows mod discovery, resource-manager reload including `mod/anomalousclasses`, and OpenAL initialization. No screen was opened or manipulated. |
| Minecraft UI visual test / playtest | **NOT TESTED** — no CUA; actual GUI scale rendering, GPU filtering, and click behavior remain for user review |

The static matrix covers 16:9, 16:10, and 4:3 at GUI Scale 2, 3, and 4 for both profile and skill-tree bounds. Preview text glyphs are rendered by Java2D; actual Minecraft glyph appearance was not inspected. The old frame reproduction illustrates the bad atlas sample/stretch but does not emulate Minecraft texture filtering or mipmaps pixel-for-pixel.

## JAR and checksum

- File: `artifacts/anomalous-classes-0.1.0-alpha.1.jar`
- Size: `31,674,627` bytes
- SHA-256: `fc9f8437295ce13eac2b87482ba1ffde58f7b9c4f60c35b3f7f83ea8a05e5aad`
- Checksum: `artifacts/anomalous-classes-0.1.0-alpha.1.jar.sha256`
- Sanitized logs: `artifacts/raw-logs.zip`
- Visual review: `ui/reviews/2026-11-11/`

The JDK compiler reports the existing `EventBusSubscriber.bus()` / `.Bus` removal warnings in `ClientModEvents.java:14`. Client startup also reported the existing vanilla goat-horn and emissive-shader warnings. No new UI startup error was observed.

## User verification

The development client remains running without GUI input. Open a test world, press `M`, and inspect all four profile frame corners, the top/bottom rails and ornaments, class artwork crop, stat columns, and buttons. Open the skill tree and hover a locked and purchasable major node; verify the concise status, wrapped effect, card bounds, SP HUD, and node icons. Repeat in Korean and English at GUI Scale 2/3/4 and 16:9/16:10/4:3. This is UI-only review; no gameplay, combat, balance, or multiplayer test was run.

---

# Build and Runtime Report — 2026-11-11 frame artifact repair

## Baseline and scope

- Fetched latest `origin/main` before editing: `93709c133b288fe046cf73f31be103ee78b8bc69`.
- Source and resource changes are scoped to `projects/anomalous-classes/`; unrelated project files were not included.
- Corrected shared profile, class-management, skill-tree HUD, and tooltip frame rendering. The 581-node graph, 900-SP totals, skill icons/backgrounds, purchases, resets, prerequisites, saves, migrations, profile contents, and class flow were preserved.

## Cause and fix

The frame art was drawn once; the bad pieces came from the source geometry. The previous panel code compressed non-seamless 24px-wide rail artwork to about 4 GUI pixels at GUI Scale 4 and repeated it along the whole edge. The previous side-jewel crops were 48×64 rather than the isolated 24×64 art, and the top/bottom crops were 64×88 rather than 32×88. Those wider crops included adjacent rail/background pixels and were overdrawn on top of the rails. The old `Graphics2D` extractor also changed RGB values on partially transparent pixels (alpha remained unchanged), adding a smaller edge-sampling risk.

Rails now stretch a single-pixel cross-section along their long axis instead of repeating the non-seamless crop. Side and center ornaments use exact isolated atlas regions. The extractor copies each RGBA pixel without compositing. The original atlas and authored frame shapes remain unchanged. Details and atlas coordinates are in [FRAME_ROOT_CAUSE_REVIEW.md](ui/reviews/2026-11-11/FRAME_ROOT_CAUSE_REVIEW.md).

## Verification

| Check | Result |
|---|---|
| Java / Gradle | OpenJDK 21.0.10 / Gradle 8.8 |
| RGBA crop comparison | **PASS** — all 14 runtime PNGs match the selected `frame_atlas.png` source pixels exactly; alpha and color deltas are zero |
| Previous extractor comparison | **REVIEWED** — alpha was unchanged; prior corner RGB differed by up to 5, and 24–45 transparent corner RGB samples per part had been reset |
| Before/after visual composites | **STATIC REVIEWED** — all four corners and both center ornaments, plus whole frame; original `surface_tile.png` under the panel and a checker outside it expose edge leakage |
| Shared UI static review | **PASS** — refreshed profile/tooltip compositions; profile and tree layout checks across 16:9, 16:10, 4:3 × GUI Scale 2, 3, 4 (18 cases) |
| `python tools/verify_graph_skilltree.py` | **PASS** — 581 nodes, six 900-SP trees, 61 icons, Korean/English, migration fixtures, and 18 viewport cases |
| `.\gradlew.bat --no-daemon --console=plain clean build --stacktrace` | **PASS** — 7 tasks; graph/migration runtime fixtures passed; `test` has no sources |
| JAR verifier | **PASS** — 31,652,487 bytes, 65 compiled classes, metadata and required resources present, no duplicate entries |
| SHA-256 | `50c21d20acea1e3f913a576a337d1e02904da1132272510187411f3200e38607` |
| Existing deprecation warnings | Two in `client/ClientModEvents.java:14` (`EventBusSubscriber.bus()` and `Bus`); unrelated and unchanged |

The static render is Java2D using the runtime PNGs and current layout math. It does not emulate Minecraft's GPU sampling or prove the in-game result.

## Runtime and user review

- **CLIENT RUNNING: YES.** No matching client process was present before launch. Started one `runClient` after the patched build; its log records NeoForge 21.1.244, `anomalousclasses`, resource reload, and OpenAL. It remains open for the user's review.
- **CLIENT TESTED: NOT RUN.** No Minecraft screen was opened or manipulated and no CUA was used. The user should enter a world and inspect Profile corners and center title trim, Skill Tree SP panel and hover card, and Class Management corners. Repeat at preferred GUI scales/aspect ratios.
- Datagen: **NOT CONFIGURED / NOT RUN**. GameTest: **NOT RUN**. Dedicated-server smoke boot: **NOT RUN**.
- Gameplay, balance, combat, saves/migration behavior, and multiplayer were not retested by this frame-only task.

## Artifact

- JAR: `artifacts/anomalous-classes-0.1.0-alpha.1.jar`
- Checksum: `artifacts/anomalous-classes-0.1.0-alpha.1.jar.sha256`
- Pixel audit and side-by-side render: `ui/reviews/2026-11-11/frame-root-cause/`
- GitHub `main` implementation commit: `66e6e3a27dd694531ba781f6415a8c818c8cbf9b`.
- Checksum file: `anomalous-classes-0.1.0-alpha.1.jar.sha256`

The verified JAR and checksum are included under the project artifacts directory. The sanitized build, JAR verifier, pixel audit, and client-startup logs are preserved in the artifacts raw-logs ZIP.

## Warnings and limits

- Compilation reports the existing deprecated NeoForge `EventBusSubscriber.Bus` API use in the client event subscriber.
- The client log includes nonfatal vanilla goat-horn sound and emissive-shader sampler warnings.
- Static font and viewport checks do not substitute for opening the screen in Minecraft. Final visual quality, real font shaping, zoom feel, and click accuracy still require user review.
- Major passive stage purchase state is persistent, but a stage whose combat implementation does not exist remains unimplemented in combat.

## User UI check

1. In the running patched client, enter a test world and open Profile with M. Inspect all four corners, top/bottom rails and center ornaments for stray squares, dark flecks, clipping, gaps, or overlaps.
2. Open Skill Tree and inspect the SP HUD frame and a hovered node card. Confirm the frame joins remain clean at the smaller panel size.
3. Open Class Management and inspect its panel corners and rails.
4. Repeat the visual check in Korean and English at GUI Scale 2, 3, and 4, using 16:9, 16:10, and 4:3 window shapes where available.

This is visual UI review only. No node purchase, reset, combat, balance, save, migration, or multiplayer test is part of this frame repair.

---

# Build and Runtime Report — Mental Dominator core loop — 2026-11-13

## Baseline and scope

- Repository: `q93503128-a11y/minecraft-java-mod-builds`, project `projects/anomalous-classes/`, branch `main`.
- Fetched `origin/main` before final integration. Local baseline and remote `main` matched at `939ba3af7b35d39942cad03c3fb962f7a1bc7113`.
- Minecraft 1.21.1 / NeoForge 21.1.244 / Java 21.0.10 / Gradle 8.8.
- Added the Mental Dominator server loop and class-management screen. Existing profile, skill tree, other class screens, 30 focus items and shaped recipes, focus slot, save data, and class-change checks were retained.

## Implemented

- Server-side R-key channeling resolves the target from the player's actual aim, checks a clear raycast, class, target family, entity ownership, current slot capacity, and psyche, then revalidates the same target each tick. Start cost, per-second cost, interruption, progress decay, cooldown, and success are decided on the server.
- Successful control keeps the original `Mob` and UUID. It adds a persistent owner marker and a world `SavedData` index. Capture clears the current combat target; release removes the marker and temporary control goals, stops navigation, clears the active target, and restores the saved `NoAI` state. The original entity, health, equipment, tame owner, villager data, native goal selectors, and other entity NBT remain in place. A persisted release tombstone protects the entity from regaining an old control link if entity NBT and the world index are saved on different ticks.
- Vanilla `PathfinderMob` entities can be targeted, including passive creatures and villagers as well as attack-capable mobs. This supports their original native AI; it does not grant passive entities attacks. Controlled combat-capable mobs receive a target-selection goal that points their existing combat AI at valid targets. Follow uses native navigation; stay suppresses follow movement while still allowing the mob's native response to a valid target. Cross-dimension follow does not take over the mob's movement selector. No teleport, clone, forced chunk load, or resurrection was added.
- Owner/team/controlled-entity checks guard target selection and damage. Player damage is denied unless the per-mob setting is enabled, server PvP is enabled, and the victim is not the owner or an ally. Loaded controlled mobs pause AI while their owner is offline, dead, or no longer the Mental Dominator; unloaded entities are never force-loaded. Loaded maintenance drains psyche, and shortage releases the lowest-threat entity first (newest first for ties). Death removes the entity record and returns its slot.
- `U` opens the server-backed Mental Dominator manager for this class, while the other classes retain the common management hub. The screen shows current/max psyche, loaded upkeep, slots, a scrollable list, only-live health for loaded entities, command/location/status, per-entity upkeep, player-damage state, individual and all follow/stay, two-step release, and the captured-species codex. Results are applied from server responses; actions include an owner revision check. M/J/U mappings and the removed K shortcut remain unchanged. `R` is a rebindable default for mental intrusion.
- Matching Mental Dominator focus equipment modifies the actual resource rules. Only the equipped matching class tier applies. The user-confirmed Incomprehensible values are max psyche +100%, upkeep −40%, and intrusion +28%; the lower tier values follow the existing class design table and remain unplaytested.

## Balance source and limits

The numeric runtime defaults are explicitly marked as **adjustable candidates**, not playtested constants. They follow `DOMINATION_BALANCE.md`, `MENTAL_DOMINATOR.md`, and the skill-tree slot/upkeep proposal: max psyche `100 + 5 × (level − 1)`, regeneration `2.5 + 0.06 × (level − 1)` per second, control factor `1 + 0.035 × (level − 1)`, 12 psyche to start, 5 per channeling second, 40 base progress per second, 20 interruption decay per second, 80 ticks cooldown, and 16-block unobstructed range. The configurable threat estimate uses base 4, max-health weight 4, attack-damage weight 1.4, and armor weight 0.3; resistance piercing affects intrusion only. Individual upkeep follows `max(0, 0.018 × T^1.4 − 0.006 × (level − 1))`, while group upkeep follows `0.05 × max(0, N − 1)^2`, with matching focus and passive reductions. Maximum control follows `3 + floor(sqrt((level − 1)/8)) + floor(multipleBondRanks/5)`.

The proposal's special-ability threat term `E` is not inferred. The current capture scope is the `minecraft` namespace plus `PathfinderMob`; modded entity adapters and non-Pathfinder families such as the Ender Dragon are not supported. This is an AI compatibility boundary, not a blanket boss immunity. Vanilla bosses that satisfy the implemented family and state checks are not rejected by a boss flag. Target threat currently uses the available vanilla health, attack-damage, and armor attributes, so unmodeled projectile/special abilities are not represented. Candidate values need actual survival playtesting before balance claims.

## Verification

| Check | Result |
|---|---|
| `java -version` / Gradle | OpenJDK 21.0.10 / Gradle 8.8 |
| `gradlew --no-daemon --console=plain clean build --stacktrace` | **PASS** — 15 actionable tasks; `check` completed |
| Mental rules verifier | **PASS** — psyche/regen, slots, 5 focus tiers and isolation, passive mapping/reductions, release-pending and tombstone NBT round-trip, and no cross-dimension follow movement |
| Management layout verifier | **PASS** — 9 cases across 16:9, 16:10, 4:3 and GUI Scale 2–4 |
| Existing regression checks | **PASS** — 581 tree nodes, six 900-SP trees, legacy migration/SP conservation, 61 skill icons, bilingual strings, existing profile/tree layouts, focus-slot persistence, and 30 shaped focus recipes |
| `tools/verify_jar.py` | **PASS** — 31,818,553 bytes; 104 compiled classes; loader metadata/assets/data and all focus item/recipe parity checks; no duplicate ZIP entries |
| Locale JSON / `git diff --check` | **PASS** |
| Development client | **RUNNING** — checked for an existing project Java client first (none found), then started the normal Gradle `runClient`. Startup logs show NeoForge 21.1.244, this mod discovered, resource reload, and audio initialization. The Minecraft process remains open; no screen was inspected or interacted with. |
| Client UI / gameplay / multiplayer | **NOT TESTED** — no world or screen was opened, no interaction or CUA was used, and no dedicated server or multiplayer session was run. |
| Datagen / GameTest | **NOT RUN** — this project has no configured datagen or GameTest task/source. |

Two existing NeoForge `EventBusSubscriber.bus()` / `Bus` removal warnings remain in `ClientModEvents.java`; Gradle also reports the project's existing Gradle 9 deprecation notice.

## Artifact

- JAR: `artifacts/anomalous-classes-0.1.0-alpha.1.jar`
- Size: `31,818,553` bytes
- SHA-256: `cb6851fc22705dd7779fc4b2a2db030628c83bbd0e3d305ce801278c7bcdac9b`
- Checksum: `artifacts/anomalous-classes-0.1.0-alpha.1.jar.sha256`
- Sanitized build and JAR-verification logs: `artifacts/raw-logs.zip`

## User playtest procedure

1. In the running dev client, create or enter a test world and select Mental Dominator. Use the existing OP-only `/class test grant-levels 10` command if level/SP test progression is needed.
2. Summon a vanilla zombie with `/summon minecraft:zombie ~ ~ ~`, aim at it unobstructed within 16 blocks, and hold the default `R` key (rebindable) until the server reports success. Verify that the original zombie remains and begins following.
3. Open `U`; select the controlled zombie, switch Follow/Stay, use All Follow/All Stay, toggle player damage, inspect live health/maintenance/location, and release after the second confirmation. Verify the released mob is the same entity and regains its normal AI.
4. Try a villager and iron golem. Check that passive mobs do not gain attack behavior. Let a controlled mob die and verify its slot disappears. Then leave/re-enter the world and inspect the remaining list and codex.
5. Use the same steps with each equipped Mental Dominator focus tier, especially the user-confirmed Incomprehensible tier. Repeat in a local multiplayer test only if needed; multiplayer has not been tested by this build task.

These are player-run gameplay checks. The running client is **not** evidence that the capture, AI, UI interactions, balance, or multiplayer have been playtested.

---

# Build and Runtime Report — class-management UI/UX — 2026-11-13

## Scope and baseline

- Repository: `q93503128-a11y/minecraft-java-mod-builds`, project `projects/anomalous-classes/`, branch `main`.
- Fetched `origin/main` before editing. Starting local/remote HEAD: `06fba9183e6f4630dfa4e60fe3f326f3031db1e4`.
- Minecraft 1.21.1 / NeoForge 21.1.244 / OpenJDK 21.0.10 / Gradle 8.8.
- This change is limited to the Mental Dominator manager presentation, focus recipe screen spacing/labels, layout regression checks, and offline design-review material. No gameplay, AI, combat, balance, persistence, or server payload code changed. Existing frame PNGs, 581-node trees, 30 focus items/recipes, and M/J/U mappings were left intact.

## Implemented

- Mental Dominator: grouped psyche/slot/upkeep summary with a server-backed psyche meter; larger creature list rows; real vanilla spawn-egg icons only when a matching item is registered; selected-row hierarchy and live health bars; type/status/health/command/upkeep/location/damage state in the detail surface; a pending server response notice; and compact navigation that clears the title area at small logical widths. The existing ownership, revision, server actions, two-step release, and codex flows are unchanged.
- Focus recipe screen: kept the five grade selectors legible as compact numeric tabs; the selected grade remains named in the detail surface and hover tooltip. Reflowed the information panel so the alternative recipe selector no longer collides with equipment/inventory status; added class-accent surface rules. Recipe catalog, displayed 3×3 patterns, equip/unequip actions, and server behavior are unchanged.
- Other five classes: created ten bilingual, offline-only layout review images plus a contact sheet, reusing existing class art/icons and menu textures. They carry a visible “DESIGN REVIEW · NOT IN GAME” badge and are not registered as screens. Swarm starts with no saved tactics and no built-in presets. The separate UI data-contract document lists what server responses are still required before these views can be connected.
- The existing outer ornamental frame assets were not edited.

## Verification

| Check | Result |
|---|---|
| `.\gradlew.bat --no-daemon --console=plain verifyMentalDominatorLayout verifyClassFocusLayout` | **PASS** — 12 viewport/GUI-scale combinations for each screen. |
| `.\gradlew.bat --no-daemon --console=plain clean build --stacktrace` | **PASS** — 15 tasks; focus item/recipe parity, class management layouts, 581-node graph/migration, profile/skill-tree, focus, and Mental Dominator checks completed. |
| Profile/skill-tree existing viewport checks | **PASS** — 16:9, 16:10, 4:3 × GUI Scale 2–4. |
| Korean/English language JSON | **PASS** — both parsed successfully. |
| Java2D review renderer | **PASS** — ten 1600×900 Korean/English images and contact sheet regenerated from current project art/texture files; representative full-size images and the contact sheet were visually inspected. |
| `git diff --check` | **PASS** — no whitespace errors. Git only reports the repository's LF-to-CRLF conversion notices. |
| `python tools/verify_jar.py artifacts/anomalous-classes-0.1.0-alpha.1.jar` | **PASS** — 31,820,748 bytes; 104 compiled classes; loader metadata and required resources present. |
| Static render versus Minecraft | Static review images are **not** Minecraft screenshots and do not validate `GuiGraphics`, native font shaping, GPU filtering, or actual click feel. |

The review renderer outputs only the five screens that do not yet have server systems; those images are design studies, not game states. Actual responsive behavior was checked for the two connected screens (Mental Dominator and Focus) and existing profile/skill-tree screens. The five review-only designs are single-canvas 1600×900 compositions, not runtime screens or viewport tests.

## Runtime status and user review

- **CLIENT RUNNING: YES.** No project `runClient` process existed before launch. Started the normal Gradle `runClient` after the clean build. Startup log shows NeoForge 21.1.244, `anomalousclasses`, resource reload, LWJGL, and audio initialization. The process remains open for the user.
- **CLIENT TESTED: NOT RUN.** No world or class-management screen was opened or manipulated, and no CUA was used. Do not treat the startup log as visual QA.
- **PLAYTESTED: NOT RUN. MULTIPLAYER TESTED: NOT RUN.** The five other class layouts are review-only images and their game backends remain absent.
- Datagen: **NOT CONFIGURED / NOT RUN**. GameTest: **NOT RUN**. Dedicated-server boot: **NOT RUN**.

To review the connected screens, enter a world and press `U` on Mental Dominator, then inspect the real server list/detail, pending response, row selection, follow/stay, damage toggle, codex, and two-step release states. Open the focus screen from its existing navigation and inspect each grade, the actual 3×3 recipe, equipment, and inventory status. Repeat in Korean/English at GUI Scale 2, 3, and 4. The five other class screens are not available in-game; inspect their bilingual review assets instead.

## Artifacts

- JAR: `artifacts/anomalous-classes-0.1.0-alpha.1.jar` — 31,820,748 bytes.
- SHA-256: `a21eed743cb5ba892583abd15b65e1a2ceeb413a46ff47152fec559f85d18feb`.
- Checksum: `artifacts/anomalous-classes-0.1.0-alpha.1.jar.sha256`.
- Five-class bilingual review set: `ui/reviews/2026-11-13/class-management-design-review/`.
- UI/server contract gaps: `ui/CLASS_MANAGEMENT_UI_DATA_CONTRACT_2026-11-13.md`.
- Sanitized build, verification, and startup logs: `artifacts/raw-logs.zip`.
- GitHub implementation commit: `ee02d5f40` (`Improve class management UI presentation`).

---

# Build and Runtime Report — urgent UI corrections — 2026-11-14

## Baseline and scope

- Repository/project: `q93503128-a11y/minecraft-java-mod-builds`, `projects/anomalous-classes/`, branch `main`.
- Fetched `origin/main` immediately before finalization. Both local `HEAD` and `origin/main` were `1fbc86e5e95d3a4b132e1f007c8a38b4354a4c65` before this change.
- Runtime target: Minecraft 1.21.1, NeoForge 21.1.244, Java 21, Gradle wrapper 8.8.
- Scope is client UI routing, screen layout, frame texture cleanup, and corresponding static regression checks. No gameplay rules, AI, balance, save format, or server ownership logic changed.

## Changes

- Profile → class management now sends `RequestClassManagementPayload`; `ClassSelectionClient` accepts the server's Mental Dominator screen response while Profile is open. Direct `U` entry clears the profile-return context. The Mental Dominator view only shows its small return-to-profile button for profile-origin navigation.
- Focus screen back/Esc now requests the current class management route instead of constructing the legacy generic hub. The legacy hub no longer duplicates Profile/Skill Tree navigation, level/XP/SP, attributes, or a focus gear button. For classes without a management data contract it shows the real class identity, a concise unavailable state, and a small class-change action. A profile return action appears only when entered from Profile.
- Mental Dominator class-change action moved into the safe lower-right footer. Follow/Stay group uses the remaining footer width. Focus recipe footer actions now clear the outer frame; compact recipe selector spacing was adjusted after the viewport verifier found an overlap.
- The existing focus equip/unequip operation remains intact because the common vanilla inventory slot backend specified by `CLASS_FOCUS_SLOT.md` is not available in this UI change. No fake inventory slot was exposed. The 30 item definitions and shaped recipe patterns remain unchanged.
- Original `frame_atlas.png` remains unchanged. Its four 160×160 corner crops matched the source atlas exactly; UV extraction was not the cause. The source corner pixels contained detached alpha 1–32 speckles (7,355–8,288 pixels per corner in the analyzed crops). The extraction tool now clears those detached low-alpha pixels and hidden RGB while retaining low-alpha antialiasing/shadow pixels within 3 px of alpha ≥33 art. The runtime crop audit reports zero mismatched pixels for all 14 parts. `MenuUi.drawPanel()` draws surface, rails, corners, and jewels once in order; no duplicate frame draw was found.
- Review images under `ui/reviews/2026-11-14/frame-pixel-repair/` are **static Java2D composites** from the runtime PNG data and the panel geometry. They are not Minecraft screenshots. They show the pixel-level before/after and isolated joins; actual GPU/client confirmation remains for the user.

## Verification

| Check | Result |
|---|---|
| `git diff --check` | PASS; only the repository's existing LF/CRLF conversion notices. |
| `python tools/verify_graph_skilltree.py` | PASS; 581 nodes, six 900-SP trees, migration fixtures, 61 icons, KO/EN, and 18 profile/tree viewport cases. |
| `tools/frame_asset_diagnostics.java` | PASS; source-atlas/crop dimensions and pixel parity for all 14 runtime frame parts; four corner crops use the cleanup transformation; static full-frame and corner/jewel comparisons generated. |
| Gradle layout checks | PASS; class management 18 context/viewport cases, Mental Dominator 24, focus recipe 12; existing GUI Scale 2–4 and 16:9/16:10/4:3 profile/tree checks passed. |
| `.\gradlew.bat --no-daemon build` | PASS after the screen layout regression verifier was updated for the new management layout and the compact focus selector was moved within the available panel. The final successful build ran all project verification tasks. |
| `python tools/verify_jar.py artifacts/anomalous-classes-0.1.0-alpha.1.jar` | PASS — 31,805,091 bytes, 104 compiled classes, loader metadata and required mod resources present, no duplicate archive entries. |
| Actual Minecraft screen inspection | NOT TESTED. No profile, U management, profile-to-management return, focus recipe screen, or GPU-rendered corners were verified in-game. |
| `CLIENT TESTED` / `PLAYTESTED` / `MULTIPLAYER TESTED` | NOT TESTED / NOT TESTED / NOT TESTED. |

## Artifacts and manual review

- JAR: `artifacts/anomalous-classes-0.1.0-alpha.1.jar` — 31,805,091 bytes.
- SHA-256: `d49aafed3d5c6b01572944799ff465597e276e3528c794ea869e1d1805a84848`.
- Checksum file: `artifacts/anomalous-classes-0.1.0-alpha.1.jar.sha256`.
- Static frame comparison: `ui/reviews/2026-11-14/frame-pixel-repair/profile_frame_before_after.png` and its `comparison/` crops.
- User should manually inspect: M → Profile → class management → return to Profile; U direct entry and Esc; Mental Dominator back/Focus/class-change controls; focus recipe at all five grades; four frame corners and top/bottom jewels; Korean and English at GUI Scale 2, 3, and 4. Repeat at 16:9, 16:10, and 4:3 if available. The dedicated inventory focus slot remains a server-interface dependency and is not represented by a fake UI control.

## 2026-11-14 — Inventory focus slot UI and read-only recipe guide

### Baseline and scope

- Repository/project: `q93503128-a11y/minecraft-java-mod-builds`, `projects/anomalous-classes/`, branch `main`.
- Fetched baseline at task start: `06824d1d6ef4f601c7edabc667f983e4c6a7416a`.
- Scope: visual integration of the existing server-backed inventory slot and separating equipment transactions from the read-only focus recipe guide. Slot storage, validation, item movement, recipes, and class rules were not changed.

### Changes

- The existing inventory menu slot remains index `46`, with its existing 16×16 hitbox at `(77, 35)`. The client draws the vanilla 18×18 slot sprite at `(76, 34)` and directly blits the 16×16 focus marker only while the synchronized slot is empty. Direct texture rendering avoids relying on a GUI-atlas registration for this standalone PNG. Occupied stacks and their vanilla item tooltips remain rendered by the real menu slot.
- The focus screen is now a read-only recipe guide: the equip/unequip controls, equipment status, inventory count, and transaction-result display were removed. The six-class × five-tier recipe catalog, shaped 3×3 layouts, grade selectors, material alternatives, ingredient/result tooltips, and server-routed return to class management remain.
- Grade effect rows are shown only for Mental Dominator, where their values match the existing server rule arrays. No effect values are invented for classes without implemented effect rules.
- Korean and English labels were updated. Existing manager navigation now names the destination as the focus recipe guide.

### Verification

| Check | Result |
|---|---|
| `python tools/verify_focus_inventory_ui.py` | PASS — slot index/geometry, vanilla preview and slot clearance, real-slot empty state, direct marker texture, read-only actions, rule-value parity, KO/EN keys, and nine 16:9/16:10/4:3 × GUI Scale 2–4 viewports. |
| `python tools/verify_focus_recipes.py data/focus_recipes.json src/main/resources build/generated/focus-resources` | PASS — all 30 shaped recipes and item definitions. |
| Translation JSON parse | PASS — `ko_kr.json` and `en_us.json`. |
| `git diff --check` | PASS — line-ending notices only. |
| `.\gradlew.bat --no-daemon --console plain clean build --stacktrace` | BLOCKED at `clean`: an already-running project `runClient` process held the generated NeoForge/Minecraft artifact JARs open. The process was not stopped. |
| `.\gradlew.bat --no-daemon --console plain build --stacktrace` | PASS — 15 tasks, including the complete project `check` task and all existing profile/tree/management verifiers. |
| `python tools/verify_jar.py build/libs/anomalous-classes-0.1.0-alpha.1.jar` | PASS — 31,812,076 bytes, 108 compiled classes, required loader metadata/assets/data, and no duplicate entries. The inventory client mixin and marker PNG are present. |
| Datagen / GameTest / dedicated-server smoke test | NOT RUN — no task was configured or requested for this UI-only change. |
| Minecraft GUI / item transaction / multiplayer review | NOT TESTED — no GUI automation was used; these checks remain for the user. |

The non-clean build reported two existing `EventBusSubscriber.bus()` / `Bus` deprecation warnings in `client/ClientModEvents.java:17`. No code was changed to address unrelated warnings.

### Artifact and manual review

- JAR: `build/libs/anomalous-classes-0.1.0-alpha.1.jar` — 31,812,076 bytes.
- SHA-256: `a0e71b1aea64d0abe066a66605577cf926dd07119a6ae5f577c3e26823f61fea`.
- Static inventory preview: [full view](ui/reviews/2026-11-14/focus-inventory-slot/inventory_static_preview.png), [slot close-up](ui/reviews/2026-11-14/focus-inventory-slot/slot_detail_static_preview.png), and [review notes](ui/reviews/2026-11-14/focus-inventory-slot/STATIC_REVIEW.md). These are static composites using the 1.21.1 vanilla inventory/slot textures and the project marker, not Minecraft screenshots.
- The existing `runClient` process was already active and held generated game artifacts during `clean`; its loaded screen classes were not inspected or considered updated by this build. Restart the client from the new JAR before manual review.
- User review: press `E`, confirm the extra focus slot is above the offhand slot and does not cover the player model or crafting slots, equip/remove the correct focus, test Shift+Click and item tooltip, then open Focus Recipes and review all five tiers and the 3×3 patterns in Korean/English at GUI Scale 2–4. Review 16:9, 16:10, and 4:3 if available.
- `CLIENT TESTED: NOT TESTED`; `PLAYTESTED: NOT TESTED`; `MULTIPLAYER TESTED: NOT TESTED`.
