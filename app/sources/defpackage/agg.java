package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class agg implements Serializable {
    public final Object[] b;

    public agg(Object[] objArr) {
        this.b = objArr;
    }

    public Object readResolve() {
        Object[] objArr = this.b;
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? cgg.s(objArr.length, (Object[]) objArr.clone()) : new xgw(objArr[0]);
        }
        return jqs.k;
    }
}
