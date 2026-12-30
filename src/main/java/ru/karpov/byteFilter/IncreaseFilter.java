package ru.karpov.byteFilter;

public class IncreaseFilter implements Filter{
    @Override
    public byte[] apply(byte[] data){
        byte[] result = new byte[data.length];

        for(int i = 0; i < data.length; i++){
            result[i] = (byte) (data[i] + 1);
        }
        return result;
    }
}
