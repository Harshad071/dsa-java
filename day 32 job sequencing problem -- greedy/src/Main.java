import java.util.ArrayList;
import java.util.Collections;

class Solution{
    static class Job{
        int id;
        int deadline;
        int profit;

        public Job(int i, int d, int p){
            id = i;
            deadline = d;
            profit = p;
        }
    }
    public static void main(String[] args){
        Integer[][] jobsinfo = {{4,20},{1,10},{1,40},{1,30}};
        ArrayList<Job> jobs = new ArrayList<>();

        for(int i =0;i<jobsinfo.length;i++){
            jobs.add(new Job(i, jobsinfo[i][0], jobsinfo[i][1]));
        }

        ArrayList<Integer> ans = new ArrayList<>();

        Collections.sort(jobs, (a,b) -> b.profit - a.profit); //sort basis on profit in descending order
        int time = 0;
        for(int i = 0;i<jobs.size();i++){
            Job curr = jobs.get(i);
            if(time < curr.deadline ){
                time++;
                ans.add(curr.id);
            }

        }
        System.out.println("Time taken is "+ time);
        System.out.println("Job id are "+ ans);
    }
}
