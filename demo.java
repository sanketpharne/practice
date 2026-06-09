class man{
        private 
        int no;
        String name;

        public 
        void setno(int a){
            no = a;
        }
        int getno(){
            return no;
        }
    }

class demo {
    public static void main(String[] args){
        man m = new man();
        int a = 10;
        String name = "Sanket";
        m.setno(10);
        System.out.println(m.getno());
    }
}