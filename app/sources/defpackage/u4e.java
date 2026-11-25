package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class u4e extends hw3 implements j4e, dfh {
    private final int arity;

    public u4e(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
    }

    @Override // defpackage.hw3
    public aeh computeReflected() {
        return tos.a.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u4e) {
            u4e u4eVar = (u4e) obj;
            return getName().equals(u4eVar.getName()) && getSignature().equals(u4eVar.getSignature()) && Intrinsics.f(getBoundReceiver(), u4eVar.getBoundReceiver()) && Intrinsics.f(getOwner(), u4eVar.getOwner());
        }
        if (obj instanceof dfh) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.j4e
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.hw3
    public dfh getReflected() {
        return (dfh) super.getReflected();
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.dfh
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.dfh
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.dfh
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.dfh
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.hw3, defpackage.aeh, defpackage.dfh
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        aeh aehVarCompute = compute();
        if (aehVarCompute != this) {
            return aehVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
