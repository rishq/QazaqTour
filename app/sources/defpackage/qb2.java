package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qb2 extends HashMap implements pb2 {
    public final long b;
    public int c = 0;

    public qb2(long j) {
        this.b = j;
    }

    public static qb2 e(long j) {
        return new qb2(j);
    }

    @Override // defpackage.pb2
    public final Map a() {
        return Collections.unmodifiableMap(this);
    }

    public final int g() {
        return this.c;
    }

    public final o42 h() {
        lb1 lb1Var = new lb1((byte) 1);
        forEach(new p42(lb1Var, (byte) 0));
        return lb1Var.j();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final Object put(iwg iwgVar, Object obj) {
        if (obj == null) {
            return null;
        }
        this.c++;
        if (size() < this.b || containsKey(iwgVar)) {
            return super.put(iwgVar, obj);
        }
        return null;
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        StringBuilder sb = new StringBuilder("AttributesMap{data=");
        sb.append(super.toString());
        sb.append(", capacity=");
        sb.append(this.b);
        sb.append(", totalAddedValues=");
        return rr4.p(sb, this.c, CoreConstants.CURLY_RIGHT);
    }
}
