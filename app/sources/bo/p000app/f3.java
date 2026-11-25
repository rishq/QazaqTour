package bo.p000app;

import com.braze.support.BrazeLogger;
import defpackage.dgh;
import defpackage.unh;
import defpackage.v0s;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0006\u001a\u00020\u00032\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ.\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00032\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lbo/app/f3;", "T", "Lv0s;", "", "<init>", "()V", "thisRef", "Ldgh;", "property", "getValue", "(Ljava/lang/Object;Ldgh;)Ljava/lang/Object;", "value", "", "setValue", "(Ljava/lang/Object;Ldgh;Ljava/lang/Object;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class f3<T> implements v0s {
    private T a;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class a extends unh implements Function0<String> {
        final /* synthetic */ T b;
        final /* synthetic */ dgh c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(T t, dgh dghVar) {
            super(0);
            this.b = t;
            this.c = dghVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Cannot assign " + this.b + " to only-set-once property " + this.c.getName();
        }
    }

    @Override // defpackage.p0s
    public T getValue(Object thisRef, dgh property) {
        thisRef.getClass();
        property.getClass();
        return this.a;
    }

    @Override // defpackage.v0s
    public void setValue(Object thisRef, dgh property, T value) {
        thisRef.getClass();
        property.getClass();
        T t = this.a;
        if (t == null) {
            this.a = value;
        } else {
            if (t.equals(value)) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new a(value, property), 3, (Object) null);
        }
    }
}
