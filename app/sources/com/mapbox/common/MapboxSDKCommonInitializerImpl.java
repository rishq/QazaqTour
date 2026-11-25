package com.mapbox.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import ch.qos.logback.core.CoreConstants;
import defpackage.klg;
import defpackage.pgj;
import defpackage.unh;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mapbox/common/MapboxSDKCommonInitializerImpl;", "Lklg;", "Lcom/mapbox/common/MapboxSDKCommon;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "initTileStoreServiceIfAvailable", "(Landroid/content/Context;)V", "create", "(Landroid/content/Context;)Lcom/mapbox/common/MapboxSDKCommon;", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MapboxSDKCommonInitializerImpl implements klg {
    private final void initTileStoreServiceIfAvailable(Context context) throws IllegalAccessException, InvocationTargetException {
        Class<?> cls;
        Method declaredMethod;
        try {
            cls = Class.forName("com.mapbox.common.tilestore.TileStoreServiceInitializer");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null || (declaredMethod = cls.getDeclaredMethod("init", Context.class)) == null) {
            return;
        }
        declaredMethod.invoke(null, context);
    }

    @Override // defpackage.klg
    public MapboxSDKCommon create(Context context) throws IllegalAccessException, InvocationTargetException {
        context.getClass();
        initTileStoreServiceIfAvailable(context);
        pgj.T("LifecycleServiceInitializer", new AnonymousClass1(context));
        return MapboxSDKCommon.INSTANCE;
    }

    @Override // defpackage.klg
    public List<Class<? extends klg>> dependencies() {
        return kotlin.collections.a.c(CoreInitializer.class);
    }

    /* JADX INFO: renamed from: com.mapbox.common.MapboxSDKCommonInitializerImpl$create$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function0<Unit> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m316invoke() {
            this.$context.bindService(new Intent(this.$context, (Class<?>) LifecycleService.class), new ServiceConnection() { // from class: com.mapbox.common.MapboxSDKCommonInitializerImpl$create$1$emptyServiceConnection$1
                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName p0) {
                }

                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName name, IBinder service) {
                }
            }, 1);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m316invoke();
            return Unit.a;
        }
    }
}
