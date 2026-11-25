package defpackage;

import java.util.Arrays;
import java.util.ServiceConfigurationError;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c0s {
    public static final dj6[] a;

    static {
        try {
            a = (dj6[]) zlv.r(vlv.b(Arrays.asList(new dj6[0]).iterator())).toArray(new dj6[0]);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static final hh4 a(ipr iprVar) {
        return new hh4(iprVar, h.b, -2, im3.SUSPEND, (byte) 2);
    }
}
