/*
// Definition for Employee.
class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
};
*/

class Solution {
    public int getImportance(List<Employee> employees, int id) {
        int ans =0;
        Queue<Employee> q = new LinkedList<>();
        for(int i = 0; i<employees.size(); i++){
            if(employees.get(i).id==id){
                q.offer(employees.get(i));
                break;
            }
        }
        while(!q.isEmpty()){
            Employee x = q.poll();
            ans+=x.importance;
            for(int i: x.subordinates){
                for(Employee y: employees){
                    if(y.id==i){
                    q.offer(y);
                    break;
                    }
                }
            }
        }
        return ans;
    }   
}