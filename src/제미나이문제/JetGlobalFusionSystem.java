package 제미나이문제;
//Jet's Global Fusion Pandemic (v2.0)


import java.util.*;

public class JetGlobalFusionSystem {
    // 전 세계 공유 데이터베이스 (static)
    static Map<String, Integer> pandemicIndex = new HashMap<>();

    static {
        pandemicIndex.put("USA", 0);
        pandemicIndex.put("UK", 0);
        pandemicIndex.put("France", 0);
    }

    // 퓨전 카테고리 (다양한 변수)
    enum FusionType {FOOD, POP, ART, GOODS}

    static class TargetCountry {
        String name;
        String localHero; // 현지 영웅
        String fusionItem; // 퓨전 아이템

        TargetCountry(String name, String hero, String item) {
            this.name = name;
            this.localHero = hero;
            this.fusionItem = item;
        }

        void spread(FusionType type, boolean isPremium) {
            String grade = isPremium ? "💎 프리미엄 도자기 에디션" : "🎁 일반 에디션";
            System.out.println("[" + name + " 침투 중] " + type + " 분야: " +
                    localHero + "의 " + fusionItem + " (" + grade + ") 배포!");

            // 잠식 지수 업데이트
            int current = pandemicIndex.get(name);
            pandemicIndex.put(name, current + (isPremium ? 15 : 5));
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 🌍 전 세계 K-퓨전 잠식 시스템 가동 ===");

        // 주요 선진국 셋업
        List<TargetCountry> targets = new ArrayList<>();
        targets.add(new TargetCountry("USA", "Aaron Judge", "PPADUN (빠던)"));
        targets.add(new TargetCountry("UK", "Son Heung-min", "한복 드리블"));
        targets.add(new TargetCountry("France", "The Louvre", "한지 모나리자"));

        // 전방위적 퓨전 전술 실행
        for (int i = 0; i < 5; i++) {
            for (TargetCountry country : targets) {
                // 1. 뮷즈 전략 (고급형/일반형 병행)
                country.spread(FusionType.GOODS, true);
                country.spread(FusionType.GOODS, false);

                // 2. 다른 변수들도 퓨전 (푸드, 팝 등)
                System.out.println("   ㄴ [추가 변수] " + country.name + "에 K-퓨전 푸드 & 팝 바이러스 주입...");
            }
            System.out.println("--- 현재 글로벌 잠식 현황: " + pandemicIndex + " ---");
        }

        System.out.println("\n결과: 전 세계 주요 국가의 Base가 한국 문화와 혼종(Hybrid)되었습니다.");
    }
}

