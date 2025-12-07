public class Sign {


    public String message;
    public int width;


    public Sign(String m, int w){
        message = m;
        width = w;
    }


    public int numberOfLines(){
        if (message.length()%width == 0)
            return message.length()/width;
        else return ((int) message.length()/width)+1;
    }
    public String getLines(){
        String newMessage = message;
        if (message.length() < width)
            return message;
        newMessage = message.substring(0, width) + ";";
        for (int i = width; i < message.length(); i+=width){
            if ((i+width) <= message.length())
                newMessage += message.substring(i, (i+width)) + ";";
            else return newMessage + message.substring(i, message.length());
        }
        return newMessage;
    }
}
