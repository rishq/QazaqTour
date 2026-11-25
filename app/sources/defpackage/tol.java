package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tol extends xol {
    public final Class s;

    public tol(Class cls) {
        super(cls, 0);
        if (cls.isEnum()) {
            this.s = cls;
        } else {
            cjd.g(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // defpackage.xol, defpackage.yol
    public final String b() {
        return this.s.getName();
    }

    @Override // defpackage.xol
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final Enum f(String str) {
        Object obj;
        str.getClass();
        Class cls = this.s;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i];
            if (c.n(((Enum) obj).name(), str, true)) {
                break;
            }
            i++;
        }
        Enum r3 = (Enum) obj;
        if (r3 != null) {
            return r3;
        }
        StringBuilder sbU = u.u("Enum value ", str, " not found for type ");
        sbU.append(cls.getName());
        sbU.append(CoreConstants.DOT);
        throw new IllegalArgumentException(sbU.toString());
    }
}
