import java.util.ArrayList;

class Task{
    private String desc;
    private boolean isCompleted; 

    public Task(String desc, boolean isCompleted){
        this.desc = desc;
        this.isCompleted = isCompleted;
    }

    public String getDesc(){
        return desc;
    }

    public boolean getisCompleted(){
        return isCompleted;
    }

    public void markAsCompleted(){
        this.isCompleted = !isCompleted;
    }
    
    public void changeDesc(String desc){
        this.desc =  desc;
    }

}

public class ToDo {
    private ArrayList<Task> toDo = new ArrayList<>();

    public void addTask(String desc){
        toDo.add(new Task(desc, false));
    }

    public void showTask(){
        for(int i=0; i<toDo.size(); i++){
            Task t = toDo.get(i);
            System.out.println(i + (t.getisCompleted() ? " [ # ] " : " [ ] " )  +t.getDesc() );
        }
    }

    public void removeTask(int id){
        if(id >= 0 && id < toDo.size()){
            toDo.remove(id);
        }
        else{
            System.out.println("Failed: Invalid ID!");
        }
        
    }

    public void markAsCompleted(int id){
        if(id >=0 && id < toDo.size()){
toDo.get(id).markAsCompleted();
    }else{
        System.out.println("Failed: Invalid ID!");
    }
        }
        
    
}
