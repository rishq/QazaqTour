package defpackage;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class xp implements j4e, Serializable {
    private final int arity;
    private final int flags;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private final String signature;

    public xp(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = (i2 & 1) == 1;
        this.arity = i;
        this.flags = i2 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xp)) {
            return false;
        }
        xp xpVar = (xp) obj;
        return this.isTopLevel == xpVar.isTopLevel && this.arity == xpVar.arity && this.flags == xpVar.flags && Intrinsics.f(this.receiver, xpVar.receiver) && Intrinsics.f(this.owner, xpVar.owner) && this.name.equals(xpVar.name) && this.signature.equals(xpVar.signature);
    }

    @Override // defpackage.j4e
    public int getArity() {
        return this.arity;
    }

    public afh getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? tos.a.c(cls) : tos.a.b(cls);
    }

    public int hashCode() {
        Object obj = this.receiver;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.owner;
        return ((((fbu.a(fbu.a((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31, 31, this.name), 31, this.signature) + (this.isTopLevel ? 1231 : 1237)) * 31) + this.arity) * 31) + this.flags;
    }

    public String toString() {
        return tos.a.j(this);
    }

    public xp(int i, Class cls, String str, String str2, int i2) {
        this(i, hw3.NO_RECEIVER, cls, str, str2, i2);
    }
}
