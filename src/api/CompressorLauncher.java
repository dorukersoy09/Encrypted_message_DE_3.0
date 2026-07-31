package api;

public class CompressorLauncher {

    private static Process process;


    public static void open(
            String sender,
            String receiver
    ){

        try {

            ProcessBuilder pb =
                    new ProcessBuilder(
                            "python3",
                            "/Users/dorukersoy/Desktop/JavaFXEncryptor 3.0/DECompressor collab/UI.py",
                            "--mode",
                            "messenger",
                            "--sender",
                            sender,
                            "--receiver",
                            receiver
                    );


            pb.inheritIO();


            process = pb.start();


            System.out.println(
                    "DECompressor opened"
            );


        }
        catch(Exception e){

            e.printStackTrace();

        }

    }


    public static void close(){

        if(process != null){

            process.destroy();

        }

    }

}