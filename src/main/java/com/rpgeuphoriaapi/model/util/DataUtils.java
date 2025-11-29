package com.rpgeuphoriaapi.model.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;

public class DataUtils {

    public static String formatar(LocalDateTime localDateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return localDateTime.format(formatter);
    }

    public static String formatar(LocalDate localDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return localDate.format(formatter);
    }

    public static LocalDate convertTo(String data) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        if (!data.isEmpty()) {
            return LocalDate.parse(data, formatter);
        }
        return null;
    }

    public static LocalDateTime convertToDateTime(String data) {
        if (!data.isEmpty()) {
            return LocalDateTime.parse(data);
        }
        return null;
    }

    public static LocalDateTime convertDateTime(String data) {
        if (!data.isEmpty()) {
            data = formataDataConversao(data);
            return LocalDateTime.parse(data);
        }
        return null;
    }

    private static String formataDataConversao(String data) {

        data = data.replace("/", "").replace("-", "");

        Integer day = Integer.parseInt(data.substring(6, 8));
        Integer month = Integer.parseInt(data.substring(4, 6));
        Integer year = Integer.parseInt(data.substring(0, 4));

        String sb = ((year.toString().length() < 2) ? "20" + year : year.toString()) +
                ((month < 10) ? "-0" + month : "-" + month) +
                ((day < 10) ? "-0" + day : "-" + day) +
                "T00:00";

        return sb;
    }

    public static LocalDate convertToDate(String data) {
        if (!data.isEmpty()) {
            return LocalDate.parse(data.substring(0, 10));
        }
        return null;
    }

    public static Calendar converterStringCalendar(String dataHora) {

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(sdf.parse(dataHora));
            return calendar;
        } catch (ParseException e) {
        }

        return null;
    }

    public static boolean equals(Calendar data1, Calendar data2) {
        return data1.get(Calendar.DAY_OF_MONTH) == data2.get(Calendar.DAY_OF_MONTH)
                && data1.get(Calendar.MONTH) == data2.get(Calendar.MONTH)
                && data1.get(Calendar.YEAR) == data2.get(Calendar.YEAR);
    }

    public static String retornaDataFormatada(LocalDateTime localDateTime) {
        StringBuilder sb = new StringBuilder();
        Integer dia = localDateTime.getDayOfMonth();
        Integer mes = localDateTime.getMonthValue();
        Integer ano = localDateTime.getYear();

        sb.append((dia < 10) ? "0" + dia : dia.toString());
        sb.append((mes < 10) ? "/0" + mes : "/" + mes);
        sb.append((ano.toString().length() < 2) ? "/20" + ano : "/" + ano);

        return sb.toString();
    }

    public static String retornaDataHoraFormatada(LocalDateTime dtAtual) {
        StringBuilder sb = new StringBuilder();
        Integer dia = dtAtual.getDayOfMonth();
        Integer mes = dtAtual.getMonthValue();
        Integer ano = dtAtual.getYear();
        Integer hora = dtAtual.getHour();
        Integer min = dtAtual.getMinute();
        Integer seg = dtAtual.getSecond();

        sb.append((dia < 10) ? "0" + dia : dia.toString());
        sb.append((mes < 10) ? "/0" + mes : "/" + mes);
        sb.append((ano.toString().length() < 2) ? "/20" + ano : "/" + ano);
        sb.append((hora < 10) ? " 0" + hora : " " + hora);
        sb.append((min < 10) ? ":0" + min : ":" + min);
        sb.append((seg < 10) ? ":0" + seg : ":" + seg);

        return sb.toString();

    }

    public static LocalDate convertToDateAnoMesDia(String data) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        if (!data.isEmpty()) {
            return LocalDate.parse(data, formatter);
        }
        return null;
    }

    public static LocalDate convertToDateTimeAnoMesDia(String data) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");
        if (!data.isEmpty()) {
            return LocalDate.parse(data, formatter);
        }
        return null;
    }

    public static BigDecimal retornaValorFormatado(String value) throws NumberFormatException {

        if (value == null || value.trim().isEmpty() || value.equals("0")) {
            return BigDecimal.ZERO;
        }

        value = value.trim();

        // Remove símbolos de moeda
        value = value.replace("R$ ", "").replace("R$", "");

        // Se tiver vírgula, considera que é formato brasileiro (usa ponto como separador de milhar)
        if (value.contains(",")) {
            value = value.replace(".", "");  // Remove pontos (milhares)
            value = value.replace(",", "."); // Troca vírgula por ponto (decimal)
        }

        // Validação: não pode ter múltiplos pontos depois da substituição
        if (value.chars().filter(ch -> ch == '.').count() > 1) {
            throw new NumberFormatException("Valor inválido, múltiplos pontos decimais: " + value);
        }

        try {
            return new BigDecimal(value);
        } catch (NumberFormatException | NullPointerException e) {
            throw new NumberFormatException("Erro ao converter para BigDecimal: " + value);
        }
    }

    public static String formatarPtBr(BigDecimal valor) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator(',');
        symbols.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0.00", symbols);

        return "R$ " + df.format(valor);
    }

}
