package ToDOList;

import java.util.ArrayList;

class Task{
    private String desc;
    private String status;

    public Task(String desc, String status){
        this.desc = desc;
        this.status = status.toUpperCase();
    }

    public String getDesc(){
        return desc;
    }

    public String getStatus(){
        return status;
    }

    public void changeStatus(String status){
        this.status = status;
    }
    
    public void changeDesc(String desc){
        this.desc =  desc;
    }

}

public class ToDo {
    private ArrayList<Task> toDo = new ArrayList<>();

    public void addTask(String desc, String status){
        toDo.add(new Task(desc, status));
    }

    public void showTask(){
        for(int i=0; i<toDo.size(); i++){
            Task t = toDo.get(i);
            System.out.println(t.getDesc() + t.getStatus());
        }
    }

    public void changeTaskStatus(int id, String status){
        
    }

    
}
