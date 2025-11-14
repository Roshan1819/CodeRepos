package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public int[] twoSum(int[] nums, int target) {



        int[] outPut = new int[2];

        for (int i = 0; i < nums.length; i++) {
            int selectNum = nums[i];
            int findNum = target - selectNum;
            for (int j = 0; j < nums.length; j++) {
                 if(j!=i && nums[j]==findNum){
                     outPut[0]=i;
                     outPut[1]=j;
                     return outPut;

                 }


            }

        }

        return outPut;
    }

    public static void main(String[] args) {

    }
}