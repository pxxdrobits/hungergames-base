package me.pedro.cubeplugins.utils;

public class Formatter {
    
    public static String formatTime(int seconds) {
        if (seconds <= 0) return "00:00";
        
        int minutes = seconds / 60;
        int secs = seconds % 60;
        
        return String.format("%02d:%02d", minutes, secs);
    }
    
    public static String formatTimeLong(int seconds) {
        if (seconds <= 0) return "0 segundos";
        
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int secs = seconds % 60;
        
        StringBuilder sb = new StringBuilder();
        
        if (hours > 0) {
            sb.append(hours).append(hours == 1 ? " hora" : " horas");
            if (minutes > 0 || secs > 0) sb.append(", ");
        }
        
        if (minutes > 0) {
            sb.append(minutes).append(minutes == 1 ? " minuto" : " minutos");
            if (secs > 0) sb.append(" e ");
        }
        
        if (secs > 0 || sb.length() == 0) {
            sb.append(secs).append(secs == 1 ? " segundo" : " segundos");
        }
        
        return sb.toString();
    }
}
