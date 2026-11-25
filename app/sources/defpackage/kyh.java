package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class kyh implements dgh {
    public final xvh b;

    public kyh(Function0 function0) {
        this.b = myh.a(f2i.PUBLICATION, function0);
    }

    @Override // defpackage.aeh
    public final Object call(Object... objArr) {
        objArr.getClass();
        return s().call(Arrays.copyOf(objArr, objArr.length));
    }

    @Override // defpackage.aeh
    public final Object callBy(Map map) {
        map.getClass();
        return s().callBy(map);
    }

    public final boolean equals(Object obj) {
        return Intrinsics.f(s(), obj);
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        return s().getAnnotations();
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return s().getParameters();
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return s().getReturnType();
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        return s().getTypeParameters();
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        return s().getVisibility();
    }

    public final int hashCode() {
        return s().hashCode();
    }

    @Override // defpackage.aeh
    public final boolean isAbstract() {
        return s().isAbstract();
    }

    @Override // defpackage.dgh
    public final boolean isConst() {
        return s().isConst();
    }

    @Override // defpackage.aeh
    public final boolean isFinal() {
        return s().isFinal();
    }

    @Override // defpackage.dgh
    public final boolean isLateinit() {
        return s().isLateinit();
    }

    @Override // defpackage.aeh
    public final boolean isOpen() {
        return s().isOpen();
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        return s().isSuspend();
    }

    public final dgh s() {
        return (dgh) this.b.getValue();
    }

    public final String toString() {
        return s().toString();
    }
}
