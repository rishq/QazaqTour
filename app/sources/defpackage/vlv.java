package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class vlv extends tlv {
    public static h76 b(Iterator it) {
        it.getClass();
        return new h76(new rz4(it, (byte) 2));
    }

    public static final s6d c(Sequence sequence, Function1 function1) {
        if (!(sequence instanceof xo00)) {
            return new s6d(sequence, new qhv((byte) 6), function1);
        }
        xo00 xo00Var = (xo00) sequence;
        return new s6d(xo00Var.a, xo00Var.b, function1);
    }

    public static h76 d(Function0 function0) {
        return new h76(new cie(function0, new f3v(function0, (byte) 4)));
    }

    public static Sequence e(Object obj, Function1 function1) {
        function1.getClass();
        return obj == null ? iaa.a : new cie(new de1(obj, (byte) 23), function1);
    }
}
