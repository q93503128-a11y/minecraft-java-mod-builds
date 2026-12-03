# 최종 직업별 효과 연결 매트릭스 (2026-12-03)
검사 기준 973c6229616e7ae1422dc45349a6adcc36ab30b4 / production 0402831. 실제 graph JSON의 57 legacy skill IDs 각각을 아래 production 서비스와 대조하였다. B=기본/랭크 효과 호출 존재; M=세부 돌파 일부 구현; U=문서 후보 또는 실제 세계 동작 미검증. 단순 문자열 연결만으로 실전 성공을 입증하지 않는다. 기존 문서 146개, Java 198개(감사 시작 스냅샷) 인벤토리는 확인했으나 전체 파일 줄별 완전 검수로 표현하지 않음.

## 정신 지배자 (10)
| ID | 생산 경로 | 확인 및 잔여 |
|---|---|---|
| deep_infiltration | MentalDominatorRules.intrusionProgressPerSecond / intrusionMilestoneFactor → MentalDominatorService | B/M 유료 침투 단계, 시간/HP/진행 보정 |
| resistance_piercing | MentalDominatorRules.effectiveThreat / intrusionMilestoneFactor | B/M 위협도 감쇄, 고위협도 단계 |
| domination_stability | MentalDominatorRules 감쇠 / MentalDominatorService.onLivingDamagePost | B/M 피격 집중 보호, 재시도 잔류 U |
| mental_bond | MentalDominatorRules.maintenancePerSecond/bondMilestoneFactor → MentalDominatorService.upkeepFor/individualUpkeep | B/M 휴식·대기·위기·최강 |
| multiple_bonds | MentalDominatorRules.maxControlled | B 슬롯, 별도 정신력 후보 U |
| distributed_attunement | MentalDominatorRules.groupMaintenancePerSecond + MentalCooperationService | B/M 실제 3개체 적중/협공 |
| shock_echo | MentalDominatorCombatService.use/침투 보정 | B/M 채널 중 사용, 20 연계 후보 U |
| suggestion_depth | MentalDominatorCombatService 암시/진행/약화 | B/M 실제 원본 생물 대상 |
| overload_duration | MentalDominatorCombatService 과부하 + MentalDominatorRules.overloadDamageFactor/overloadUpkeepFactor | B/M 주/주변, 원본 외부 특기 U |
| containment_expansion | MentalDominatorCombatService 봉쇄/후속 | B/M PvP 감속/해제 및 서버 검증 |
## 인형술사 (10)
| ID | 생산 경로 | 확인 및 잔여 |
|---|---|---|
| frame_refinement | PuppeteerRules.stats | B HP, 자세 복귀 U |
| material_use | PuppetService workshopAction/경제, PuppetEconomy | B/M 수리·해체 반환 |
| module_adaptation | PuppetEntity / PuppetCombatService | B/M 근접 베기, 투사 정확도, 방패 각도; 상황별 최적화 U |
| connection_strength | PuppetService.designateTarget | B 거리, 경로/진형 U |
| spare_threads | PuppeteerRules.maxActive | B +1/10랭크 |
| response_attunement | PuppeteerRules.targetScanInterval / PuppetEntity / PuppetCombatService | B/M 탐색·호위·후방·실제 차단 연계 |
| weapon_tuning | PuppeteerRules.stats / PuppetCombatService | B/M 무장 피해·방패, 개별 연출/정밀 사격 U |
| guarded_joints | PuppeteerRules.incomingDamageFactor / PuppetCombatService | B/M 피해 경감·3D 차단, 비방패 방어자세 U |
| mobility_axis | PuppeteerRules.stats | B 이동, 접힘/위험 회피 U |
| emergency_repair | PuppetAbilityService | B/M 실제 재료 회복·보존 쿨, 준비 동작 U |
## 기생술사 (10)
| ID | 생산 경로 | 확인 및 잔여 |
|---|---|---|
| infiltration_precision | ParasiteRules 침투 시간 / ParasiteService.tickChannel | B/M 같은 숙주 조준 상실 유예 |
| infiltration_resistance | ParasiteRules.infiltrationDamageFactor / ParasiteService.interruptIntrusion | B/M 약한 피격 손실 감소 |
| biological_analysis | ParasiteSavedData.reward | B BD, 첫 고난도 성취 후보 U |
| species_adaptation | ParasiteSavedData.reward | B 종 숙련/100 영구 계승, 세부 피드백 U |
| tissue_reinforcement | ParasiteRules.healthMultiplier | B 실제 숙주 HP, 낮은 HP 넉백 U |
| attack_adaptation | ParasiteRules.damageMultiplier | B 공격 배율, 후속타 후보 U |
| body_control | ParasiteRules.movementMultiplier | B 이동, 외부 원본 이동 U |
| survival_transfer | ParasiteRules maxEmergencyCharges / ParasiteSavedData | B/M 3단계 충전/죽음 |
| self_repair | ParasiteAbilityService / ParasiteRules.canPreserveRepair | B/M 수복·중단·쿨 |
| human_mimicry | ParasiteRules.humanMaximum → ParasiteService.applyHumanStats | B 인간 HP, 배출 피드백 U |
## 결계술사 (9)
| ID | 생산 경로 | 확인 및 잔여 |
|---|---|---|
| spatial_aiming | BarrierRules.reach | B 사거리 |
| lasting_inscription | BarrierRules.lifetime | B 시간, 압축 고정 파동 |
| multiple_deployment | BarrierRules.capacity | B 3/4/5 |
| compression_density | BarrierRules.compression | B 피해 |
| focused_pressure | BarrierRules.compression | B 작은 압축 |
| barrier_link | BarrierRules.compression / BarrierCasterService.Boundary.linkFactor | B 격리 연계 |
| defense_density | BarrierRules.integrity | B 방호 내구 |
| sealing_strength | BarrierRules.integrity | B 격리 내구 |
| quick_barrier | BarrierRules.flashIntegrity | B 순간 방벽 |
결계 3종/3크기/4파/전체 증폭과 R 편집/G 반복의 데이터·서버 흐름 확인; 3D 미리보기/위치·판정 실제 시각 U.
## 계약술사 (9)
| ID | 생산 경로 | 확인 및 잔여 |
|---|---|---|
| flesh_inscription | PactBlessingService.combined | B HP 가호 |
| martial_attunement | PactBlessingService.combined | B 공격 가호 |
| crisis_resistance | PactCombatService.incoming | B 방어 계수 |
| power_condensation | PactCombatService.activePower | B 직접 권능 |
| woven_arms | PactCombatService.input/onDamagePre | B/M 무장 직조 창 |
| ritual_cycle | PactCombatService.input / PactPassiveRules.cooldownMillis | B 쿨, 4위계 분류 U |
| relationship_resonance | PactCombatService.activePower | B 관계 |
| deepening_internalization | PactBlessingService.effective | B 심화 가호 |
| dual_attunement | PactCombatService.activePower | B/M 서로 다른 계약 권능 |
16 patron × 2 심화, 23 직접 권능 모두 실제 switch handler 존재, 16 offering/release 목록 내 중복 item 없음. 1위계 7: isael mark/ward, velkan ashen_strike, urgen giants_fist/ground_shatter, ridna star_step/starlight. 2위계 6: karda storm_leap/thunder_slam, nerea tide_grasp/abyss_pressure, shero observed_retribution, hastel advance_claim. 3위계 5: sevenwing final_verdict, merzad royal_flame, taron kings_stone_armor/mountain_sunder, arken record_reprise. 4위계 5: nahar black_star_rebirth, rakiel first_oath_sword, ormas continent_skin/continent_break, viar first_root. 핫키 저장/빈칸 및 추가·해약 보존 수정. 48 고유 자동패시브의 전체 전투 분기 실제 성공 및 모든 미확정 금기/현현은 U.
## 군체술사 (9)
| ID | 생산 경로 | 확인 및 잔여 |
|---|---|---|
| sharp_jaws | SwarmGrowthRules.normalAttackFactor → SwarmCasterService | B 기본 타격 |
| assault_tactics | SwarmGrowthRules.rushAttackFactor / SwarmCasterService.updateRole | B/M 급습 |
| sacrifice_instinct | SwarmGrowthRules.sacrificeAttackFactor / SwarmCasterService | B/M 소모 |
| hard_shell | SwarmGrowthRules.durabilityFactor / onNodeHit | B 실제 Post 피해 |
| ballistic_sense | SwarmGrowthRules.guardMoveFactor / projectedGuardPosition | B/M 투사체 방향 |
| escort_formation | SwarmGrowthRules.durabilityFactor/transferBudget | B/M 보호군 |
| natural_fission | SwarmGrowthRules.regenerationTicks / State.advance | B 증식 |
| regrouping | SwarmGrowthRules.transferBudget/regroupMoveFactor | B/M 재결집 |
| pack_tracking | SwarmGrowthRules.chaseSpeedFactor/flightSpeed | B 추적·비행 |
공통 N 보존과 4개 물리 proxy, 8 사용자 전술, 1만 상태전이/100 저장 복원(6517d7d PASS). G 이동 유지형 휠과 실제 콜라이더/렌더/성능 U.

## 연결/계산 재검수
- 6 graph 비용 각각 900SP; 581 unique 구매 노드, 57 legacy ID, 총 1685 old ranks. Lv50 누적 19055 XP, Lv301 718264/900SP. 장비 30개 3×3 및 2~5등급 이전 같은 직업 장비 1개 확인.
- ClassNetwork: C2S 28 unique, S2C 10 unique, protocol server/client4. 20 mutation packet 진입 alive/non-spectator 제한. `/class test grant-levels` OP2, 기존 /pact와 /swarm 보존. AnomalousClasses 등록 79 EVENT_BUS listener 호출 지점 정적 확인. 실제 handshake/latency/UI는 미실행.
- 클래스 활성화/비전투 lock/기존 효과 정리/Focus slot46/저장/Graph migration, owner resolver와 actual Post XP/BD/swarm damage, block lifecycle 교차 확인. 비정상 종료·다른 모드의 직접 NBT 변경·외부 보호와 지연 공격 전체 미증명.
- 수치 실전 밸런스: Lv300 기본 정신9 지배 슬롯/인형4 슬롯/군체112 N 및 full attack nominal44 DPS/기생 level-only HP 1.3588, DMG 1.598. 이는 동등 전투력 판정 아님. 실제 30h/전투/모드 월드/네트워크 latency/FPS/TPS/시각 타이밍은 Codex와 사용자 후속 검증.
- 현재 작업은 정본을 재설계하지 않는 서버 코드 검수. 미완료 후보를 삭제/가짜 효과로 만들지 않음. 사용자 직접 플레이는 Codex 검수/디자인 이후로 변경됨.
