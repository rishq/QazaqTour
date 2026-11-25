package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class h1v implements d3l {
    public static final Logger d = Logger.getLogger(h1v.class.getName());
    public static final boolean e;
    public static final Pattern f;
    public static final d3l g;
    public final du2 a;
    public final ut2 b;
    public final Map c;

    static {
        boolean z;
        try {
            Class.forName("io.opentelemetry.api.incubator.metrics.ExtendedDefaultMeterProvider");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        e = z;
        f = Pattern.compile("([A-Za-z]){1}([A-Za-z0-9\\_\\-\\./]){0,254}");
        g = rp8.b.a("noop").build();
    }

    public h1v(du2 du2Var, ut2 ut2Var, List list, cu2 cu2Var) {
        new ArrayList();
        this.b = ut2Var;
        this.a = du2Var;
        this.c = (Map) list.stream().collect(Collectors.toMap(Function.identity(), new wc2((byte) 9)));
    }

    public static boolean c(String str) {
        if (f.matcher(str).matches()) {
            return true;
        }
        Level level = Level.WARNING;
        Logger logger = d;
        if (!logger.isLoggable(level)) {
            return false;
        }
        logger.log(level, d6e.B("Instrument name \"", str, "\" is invalid, returning noop instrument. Instrument names must consist of 255 or fewer characters including alphanumeric, _, ., -, /, and start with a letter."), (Throwable) new AssertionError());
        return false;
    }

    @Override // defpackage.d3l
    public final sjj a(String str) {
        if (c(str)) {
            return e ? new m5c(this, str) : new ymg(this, str);
        }
        return g.a("noop");
    }

    @Override // defpackage.d3l
    public final wij b(String str) {
        if (c(str)) {
            return e ? new k5c(this, str) : new swf(this, str);
        }
        return g.b("noop");
    }

    public final String toString() {
        return "SdkMeter{instrumentationScopeInfo=" + this.b + "}";
    }
}
