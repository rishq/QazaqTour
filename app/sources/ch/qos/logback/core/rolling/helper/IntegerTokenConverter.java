package ch.qos.logback.core.rolling.helper;

import ch.qos.logback.core.pattern.DynamicConverter;
import ch.qos.logback.core.pattern.FormatInfo;
import defpackage.ea20;
import defpackage.k530;

/* JADX INFO: loaded from: classes.dex */
public class IntegerTokenConverter extends DynamicConverter<Object> implements MonoTypedConverter {
    public static final String CONVERTER_KEY = "i";

    @Override // ch.qos.logback.core.pattern.Converter
    public String convert(Object obj) {
        if (obj == null) {
            k530.l("Null argument forbidden");
            return null;
        }
        if (obj instanceof Integer) {
            return convert(((Integer) obj).intValue());
        }
        StringBuilder sb = new StringBuilder("Cannot convert ");
        sb.append(obj);
        ea20.m(sb, " of type", obj.getClass().getName());
        return null;
    }

    @Override // ch.qos.logback.core.rolling.helper.MonoTypedConverter
    public boolean isApplicable(Object obj) {
        return obj instanceof Integer;
    }

    public String convert(int i) {
        String string = Integer.toString(i);
        FormatInfo formattingInfo = getFormattingInfo();
        if (formattingInfo == null) {
            return string;
        }
        int min = formattingInfo.getMin();
        StringBuilder sb = new StringBuilder();
        for (int length = string.length(); length < min; length++) {
            sb.append('0');
        }
        sb.append(string);
        return sb.toString();
    }
}
