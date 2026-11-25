package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class zva implements ydv {
    public static final yva Companion = new yva();
    public static final egh[] f = {null, null, null, new ydi(gdx.a, cn3.V(eh1.a))};
    public final String b;
    public final Object c;
    public final Object d;
    public final Map e;

    public /* synthetic */ zva(int i, String str, Object obj, Object obj2, Map map) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, xva.a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i & 2) == 0) {
            this.c = null;
        } else {
            this.c = obj;
        }
        if ((i & 4) == 0) {
            this.d = null;
        } else {
            this.d = obj2;
        }
        if ((i & 8) == 0) {
            this.e = null;
        } else {
            this.e = map;
        }
    }

    @Override // defpackage.ydv
    public final Object a(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -450004177) {
            if (str.equals("metadata")) {
                return this.e;
            }
            return null;
        }
        if (iHashCode == 106079) {
            if (str.equals(Action.KEY_ATTRIBUTE)) {
                return this.b;
            }
            return null;
        }
        if (iHashCode == 111972721 && str.equals("value")) {
            return this.c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zva)) {
            return false;
        }
        zva zvaVar = (zva) obj;
        return Intrinsics.f(this.b, zvaVar.b) && Intrinsics.f(this.c, zvaVar.c) && Intrinsics.f(this.d, zvaVar.d) && Intrinsics.f(this.e, zvaVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Object obj = this.c;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode3 = (iHashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Map map = this.e;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EvaluationVariant(key=");
        sb.append(this.b);
        sb.append(", value=");
        sb.append(this.c);
        sb.append(", payload=");
        sb.append(this.d);
        sb.append(", metadata=");
        return fbu.m(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public zva(String str, Object obj, Object obj2, LinkedHashMap linkedHashMap) {
        str.getClass();
        this.b = str;
        this.c = obj;
        this.d = obj2;
        this.e = linkedHashMap;
    }
}
