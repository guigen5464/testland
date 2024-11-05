package work.guigen.knowledge;

import lombok.Getter;

/**
 * 动态规划，背包问题
 */
public class DP1 {
    private int[] weight = new int[]{3, 5, 2, 4, 3, 3, 8};
    private int[] value = new int[]{20, 30, 40, 60, 70, 20, 30};
    private int maxWeight = 20;
    @Getter
    private int[][] maxValues = new int[7][20];
    @Getter
    private int[][] weightOfMaxValues = new int[7][20];

    public void calculateMaxValue() {
        for (int i = 0; i < weight.length; i++) {
            for (int j = 0; j < 20; j++) {
                int currentWeight = weight[i];
                if (i == 0) {
                    // 如果是第一个加入的，只考虑重量是否大于总重
                    if (currentWeight <= j) {
                        maxValues[i][j] = value[i];
                        weightOfMaxValues[i][j] = currentWeight;
                    } else {
                        maxValues[i][j] = 0;
                        weightOfMaxValues[i][j] = 0;
                    }
                } else {
                    int weightWithoutCurrent = weightOfMaxValues[i - 1][j];
                    int valueWithoutCurrent = maxValues[i - 1][j];
                    int weightWithCurrent = 0;
                    int valueWithCurrent = 0;
                    if (weight[i] <= j) {
                        // 如果大于等于的话，是否需要单独设置 weightWithCurrent = weightOfMaxValue[i][j-1]?
                        int previousWeight = j - currentWeight;
                        weightWithCurrent = weightOfMaxValues[i][previousWeight] + weight[i];
                        valueWithCurrent = maxValues[i][previousWeight] + value[i];
                    }
                    if (valueWithoutCurrent >= valueWithCurrent) {
                        maxValues[i][j] = valueWithoutCurrent;
                        weightOfMaxValues[i][j] = weightWithoutCurrent;
                    } else {
                        maxValues[i][j] = valueWithCurrent;
                        weightOfMaxValues[i][j] = weightWithCurrent;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        DP1 dp1 = new DP1();
        dp1.calculateMaxValue();
        for (int[] maxValues : dp1.getMaxValues()) {
            for (int maxValue : maxValues) {
                System.out.print(maxValue + "\t");
            }
            System.out.println();
        }
        System.out.println();
        for (int[] weightOfMaxValues : dp1.getWeightOfMaxValues()) {
            for (int weightOfMaxValue : weightOfMaxValues) {
                System.out.print(weightOfMaxValue + "\t");
            }
            System.out.println();
        }
    }

}
