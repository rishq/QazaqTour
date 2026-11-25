package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class okr extends hw3 implements dgh {
    private final boolean syntheticJavaProperty;

    public okr(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = (i & 2) == 2;
    }

    @Override // defpackage.hw3
    public aeh compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof okr) {
            okr okrVar = (okr) obj;
            return getOwner().equals(okrVar.getOwner()) && getName().equals(okrVar.getName()) && getSignature().equals(okrVar.getSignature()) && Intrinsics.f(getBoundReceiver(), okrVar.getBoundReceiver());
        }
        if (obj instanceof dgh) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.hw3
    public dgh getReflected() {
        if (!this.syntheticJavaProperty) {
            return (dgh) super.getReflected();
        }
        k530.o("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.dgh
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // defpackage.dgh
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        aeh aehVarCompute = compute();
        if (aehVarCompute != this) {
            return aehVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    public okr() {
        this.syntheticJavaProperty = false;
    }
}
