package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wc10 implements xvh, Serializable {
    public Function0 b;
    public Object c;

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new hlg(getValue());
    }

    @Override // defpackage.xvh
    public final boolean a() {
        return this.c != q610.a;
    }

    @Override // defpackage.xvh
    public final Object getValue() {
        Object obj = this.c;
        if (obj != q610.a) {
            return obj;
        }
        Function0 function0 = this.b;
        function0.getClass();
        Object objInvoke = function0.invoke();
        this.c = objInvoke;
        this.b = null;
        return objInvoke;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
