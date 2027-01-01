class Loop{
	public static void main(String... args) throws Exception{
		for(int i=1;i<10;i++){
			System.out.println("Hello:"+i);
			Thread.sleep(2000);
		}
		for(int i=1;i<10;i++){
			System.out.println("LBEF:"+i);
			Thread.sleep(2000);
		}
	}
}