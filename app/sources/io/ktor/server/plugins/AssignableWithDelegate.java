package io.ktor.server.plugins;

import defpackage.dgh;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\t\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\bH\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ,\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lio/ktor/server/plugins/AssignableWithDelegate;", "", "T", "Lkotlin/Function0;", "property", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "thisRef", "Ldgh;", "getValue", "(Ljava/lang/Object;Ldgh;)Ljava/lang/Object;", "value", "", "setValue", "(Ljava/lang/Object;Ldgh;Ljava/lang/Object;)V", "Lkotlin/jvm/functions/Function0;", "getProperty", "()Lkotlin/jvm/functions/Function0;", "assigned", "Ljava/lang/Object;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class AssignableWithDelegate<T> {
    private T assigned;
    private final Function0<T> property;

    /* JADX WARN: Multi-variable type inference failed */
    public AssignableWithDelegate(Function0<? extends T> function0) {
        function0.getClass();
        this.property = function0;
    }

    public final Function0<T> getProperty() {
        return this.property;
    }

    public final T getValue(Object thisRef, dgh property) {
        thisRef.getClass();
        property.getClass();
        T t = this.assigned;
        return t == null ? (T) this.property.invoke() : t;
    }

    public final void setValue(Object thisRef, dgh property, T value) {
        thisRef.getClass();
        property.getClass();
        value.getClass();
        this.assigned = value;
    }
}
