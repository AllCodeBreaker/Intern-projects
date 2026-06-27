
public class DataTypeHandler {
    
    public String findDataTypeOfString(String data){
        try{
            //Trying Int
            Integer.parseInt(data); 
            return "int";
        }
        catch(NumberFormatException e1 ){
            try{
                Double.parseDouble(data);
                return "double";
            }
            catch(NumberFormatException e2){
                return "string";
            }
        }
        
    }
    public boolean checkAnyOneString(String data1, String data2){
        if(findDataTypeOfString(data1).equals("string") || findDataTypeOfString(data2).equals("string")){
            return true;
        }else{
            return false;
        }
    }

    public boolean checkAnyOneDouble(String data1, String data2){
        if(findDataTypeOfString(data1).equals("double") || findDataTypeOfString(data2).equals("double")){
            return true;
        }else{
            return false;
        }
    }
}
