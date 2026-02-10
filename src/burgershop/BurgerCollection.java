/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package burgershop;

/**
 *
 * @author pc
 */
public class BurgerCollection {
    private Burger[] burgerArray=new Burger[]{
        new Burger("B0001","0775456105","Nimal",5,0),
        new Burger("B0002","0382222700","Bimal",7,0),
        new Burger("B0003","0382222700","Bimal",2,1),
        new Burger("B0004","0382225888","Amara",9,2),
        new Burger("B0005","0717640600","Sama",3,1),
        new Burger("B0006","0123456788","Amal",5,2),
        new Burger("B0007","0382222799","Kamal",7,1),
        new Burger("B0008","0382222711","Suvimal",2,1),
        new Burger("B0009","0382225822","Amarapala",9),
        new Burger("B0010","0717640633","Nayana",3)
    };
    
    
    public void addNewBurger(Burger burger){
        extendsArray();
        burgerArray[burgerArray.length-1]=burger;
    }
    
    private void extendsArray(){
        Burger[] tempBurgerArray=new Burger[burgerArray.length+1];
        for (int i = 0; i < burgerArray.length; i++) {
            tempBurgerArray[i]=burgerArray[i];
        }
        burgerArray=tempBurgerArray;
    }
    public String generateOrderId(){
        if(burgerArray.length==0){
            return "B0001";
        }
        String lastOrderId=burgerArray[burgerArray.length-1].getOrderId();
        int lastOrderIdNumber=Integer.parseInt(lastOrderId.substring(1));
        return String.format("B%04d", lastOrderIdNumber+1);
    }
    public Burger searchBurger(String orderId){
        for (Burger burger : burgerArray) {
            if(burger.getOrderId().equalsIgnoreCase(orderId)){
                return burger;
            }
        }
        return null;
    }
    
    public String getStatusText(int status){
        return switch (status) {
            case Burger.PREPAIRING -> "Preparing";
            case Burger.DELIVERED -> "Delivered";
            case Burger.CANCELLED -> "Cancelled";
            default -> "Preparing";
        };
    }
    
    public Burger searchCustomerId(String customerId){
        for (int i = 0; i <burgerArray.length; i++) {
            if(burgerArray[i].getCustomerId().equalsIgnoreCase(customerId)){
                return burgerArray[i];
            }
        }
        return null;
    }
    
    public Burger searchOrderId(String orderId){
        for (int i = 0; i <burgerArray.length; i++) {
            if(burgerArray[i].getOrderId().equalsIgnoreCase(orderId)){
                return burgerArray[i];
            }
        }
        return null;
    }
    
    public void updateBurger(int index,Burger update){
        if(index>=0 && index < burgerArray.length){
            burgerArray[index]=update;
        }else{
            System.out.println("Invalid index — cannot update burger.");
        }
    }
    
    public Burger[] toArray(){
        Burger[] tempBurgerArray =new Burger[burgerArray.length];
        for (int i = 0; i < burgerArray.length; i++) {
            tempBurgerArray[i]=burgerArray[i];
        }
        return tempBurgerArray;
    }
    
    public boolean search(String[] ar, String custId){
        for (int i = 0; i < ar.length; i++){
            if(ar[i].equalsIgnoreCase(custId)){
              return true;
                }
        }
        return false;	
    }
    
    public int indexOfOrderId(String orderId){
        for (int i = 0; i <burgerArray.length; i++) {
            if(burgerArray[i].getOrderId().equalsIgnoreCase(orderId)){
                return i;
            }
        }
        return -1;
    }
    
    public Burger removeDup(){
            String[]dupRemCustArray=new String[0];
                for (int i = 0; i <burgerArray.length; i++){
                        if(!search(dupRemCustArray,burgerArray[i].getCustomerId())){
                                String[] tempCustomerIdArray=new String[dupRemCustArray.length+1];
                                for(int j=0; j<dupRemCustArray.length; j++){
                                        tempCustomerIdArray[j]=dupRemCustArray[j];
                                }
                                tempCustomerIdArray[tempCustomerIdArray.length-1]=burgerArray[i].getCustomerId();
                                dupRemCustArray=tempCustomerIdArray;
                        }
                }
                String[] dupCustNameArray=new String[0];
                for (int i = 0; i <burgerArray.length; i++){
                        if(!search(dupCustNameArray,burgerArray[i].getCustomerName())){
                                String[] tempCustomerNameArray=new String[dupCustNameArray.length+1];
                                for(int j=0; j<dupCustNameArray.length; j++){
                                        tempCustomerNameArray[j]=dupCustNameArray[j];
                                }
                                tempCustomerNameArray[tempCustomerNameArray.length-1]=burgerArray[i].getCustomerName();
                                dupCustNameArray=tempCustomerNameArray;
                        }
                }
				
		double[] totalAmountArray=new double[dupRemCustArray.length];
                for (int i = 0; i <dupRemCustArray.length; i++){
                        double total=0;
                        for(int j = 0; j<burgerArray.length; j++){
                                if(dupRemCustArray[i].equalsIgnoreCase(burgerArray[j].getCustomerId())){
                                        total+=burgerArray[j].getOrderQty();
                                }
                        }
                        totalAmountArray[i]=total*Burger.UNIT_PRICE;
                }

                int size=burgerArray.length;
                for (int i =size-1; i>0; i--){
                        for(int j=0; j<i-1; j++){
                                if(totalAmountArray[j]<totalAmountArray[j+1]){
                                        double tempTotal=totalAmountArray[j];
                                        totalAmountArray[j]=totalAmountArray[j+1];
                                        totalAmountArray[j+1]=tempTotal;

                                        String tempId=dupRemCustArray[j];
                                        dupRemCustArray[j]=dupRemCustArray[j+1];
                                        dupRemCustArray[j+1]=tempId;

                                        String tempName=dupCustNameArray[j];
                                        dupCustNameArray[j]=dupCustNameArray[j+1];
                                        dupCustNameArray[j+1]=tempName;
                                        }
                                }	
                        }	
        return null;
        }
    
	
}
