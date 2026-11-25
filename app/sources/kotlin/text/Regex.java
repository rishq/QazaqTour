package kotlin.text;

import ch.qos.logback.core.pattern.parser.Parser;
import defpackage.alk;
import defpackage.cie;
import defpackage.cps;
import defpackage.eps;
import defpackage.fps;
import defpackage.gps;
import defpackage.ngr;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\u0018\u0000 \u00132\u00060\u0001j\u0002`\u0002:\u0002\u0014\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lkotlin/text/Regex;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "pattern", "<init>", "(Ljava/lang/String;)V", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "", "replacement", Parser.REPLACE_CONVERTER_WORD, "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "c", "eps", "cps", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class Regex implements Serializable {
    public static final cps c = new cps(null);
    public final Pattern b;

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str, gps gpsVar) {
        str.getClass();
        gpsVar.getClass();
        cps cpsVar = c;
        int value = gpsVar.getValue();
        cpsVar.getClass();
        Pattern patternCompile = Pattern.compile(str, (value & 2) != 0 ? value | 64 : value);
        patternCompile.getClass();
        this(patternCompile);
    }

    public static alk b(Regex regex, CharSequence charSequence) {
        regex.getClass();
        charSequence.getClass();
        Matcher matcher = regex.b.matcher(charSequence);
        matcher.getClass();
        if (matcher.find(0)) {
            return new alk(matcher, charSequence);
        }
        return null;
    }

    public static cie c(Regex regex, String str) {
        regex.getClass();
        str.getClass();
        if (str.length() >= 0) {
            return new cie(new ngr(regex, str, (byte) 6), fps.b);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + str.length());
    }

    private final void readObject(ObjectInputStream input) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        Pattern pattern = this.b;
        String strPattern = pattern.pattern();
        strPattern.getClass();
        return new eps(strPattern, pattern.flags());
    }

    public final boolean a(CharSequence charSequence) {
        charSequence.getClass();
        return this.b.matcher(charSequence).find();
    }

    public final String d() {
        String strPattern = this.b.pattern();
        strPattern.getClass();
        return strPattern;
    }

    public final alk e(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.b.matcher(charSequence);
        matcher.getClass();
        if (matcher.matches()) {
            return new alk(matcher, charSequence);
        }
        return null;
    }

    public final boolean f(CharSequence charSequence) {
        charSequence.getClass();
        return this.b.matcher(charSequence).matches();
    }

    public final String g(String str, Function1 function1) {
        str.getClass();
        alk alkVarB = b(this, str);
        if (alkVarB == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        do {
            sb.append((CharSequence) str, i, alkVarB.c().b);
            sb.append((CharSequence) function1.invoke(alkVarB));
            i = alkVarB.c().c + 1;
            alkVarB = alkVarB.next();
            if (i >= length) {
                break;
            }
        } while (alkVarB != null);
        if (i < length) {
            sb.append((CharSequence) str, i, length);
        }
        return sb.toString();
    }

    public final List h(int i, CharSequence charSequence) {
        charSequence.getClass();
        StringsKt__StringsKt.A(i);
        Matcher matcher = this.b.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return kotlin.collections.a.c(charSequence.toString());
        }
        int i2 = 10;
        if (i > 0 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i3 >= 0 && arrayList.size() == i3) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final String replace(CharSequence input, String replacement) {
        input.getClass();
        replacement.getClass();
        String strReplaceAll = this.b.matcher(input).replaceAll(replacement);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final String toString() {
        String string = this.b.toString();
        string.getClass();
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this(patternCompile);
    }

    public Regex(Pattern pattern) {
        pattern.getClass();
        this.b = pattern;
    }
}
