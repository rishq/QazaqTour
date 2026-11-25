package com.mapbox.common.logger;

import android.util.Log;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import defpackage.bhj;
import defpackage.e6y;
import defpackage.k1l;
import defpackage.unh;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0016\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0018J\u001d\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u001aJ+\u0010\u0016\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001aJ+\u0010\u001c\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u0017J\u001d\u0010\u001d\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001aJ+\u0010\u001d\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u0017J\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0018J\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u001aJ+\u0010\u001e\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010\u0017J\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u0018J\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010\u001aJ+\u0010\u001f\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001f\u0010\u001bR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!R(\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\"\u0010#\u0012\u0004\b(\u0010\u0003\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010*¨\u0006+"}, d2 = {"Lcom/mapbox/common/logger/MapboxLogger;", "Lbhj;", "<init>", "()V", "", "requiredLogLevel", "", "tag", "msg", "", "tr", "Lkotlin/Function0;", "", "logBlock", "log", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "Lcom/mapbox/common/logger/LoggerObserver;", "observer", "setObserver", "(Lcom/mapbox/common/logger/LoggerObserver;)V", "removeObserver", "Lk1l;", "v", "(Lk1l;)V", "(Lk1l;Ljava/lang/Throwable;)V", "Le6y;", "(Le6y;Lk1l;)V", "(Le6y;Lk1l;Ljava/lang/Throwable;)V", DateTokenConverter.CONVERTER_KEY, IntegerTokenConverter.CONVERTER_KEY, "w", "e", "DEFAULT_TAG", "Ljava/lang/String;", "logLevel", "I", "getLogLevel", "()I", "setLogLevel", "(I)V", "getLogLevel$annotations", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "liblogger_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MapboxLogger implements bhj {
    private static final String DEFAULT_TAG = "MapboxLogger";
    public static final MapboxLogger INSTANCE = new MapboxLogger();
    private static volatile int logLevel = 2;
    private static final AtomicReference<LoggerObserver> observer = new AtomicReference<>();

    private MapboxLogger() {
    }

    private final void log(int requiredLogLevel, String tag, String msg, Throwable tr, Function0<Unit> logBlock) {
        if (logLevel <= requiredLogLevel) {
            logBlock.invoke();
            LoggerObserver loggerObserver = observer.get();
            if (loggerObserver != null) {
                loggerObserver.log(requiredLogLevel, new LogEntry(tag, msg, tr));
            }
        }
    }

    @Override // defpackage.bhj
    public void d(e6y tag, k1l msg, Throwable tr) {
        msg.getClass();
        log(3, tag != null ? tag.a : null, msg.a, tr, new AnonymousClass1(tag, msg, tr));
    }

    @Override // defpackage.bhj
    public void e(e6y tag, k1l msg, Throwable tr) {
        msg.getClass();
        log(6, tag != null ? tag.a : null, msg.a, tr, new C03051(tag, msg, tr));
    }

    public final int getLogLevel() {
        return logLevel;
    }

    @Override // defpackage.bhj
    public void i(e6y tag, k1l msg, Throwable tr) {
        msg.getClass();
        log(4, tag != null ? tag.a : null, msg.a, tr, new C03061(tag, msg, tr));
    }

    public final void removeObserver() {
        observer.set(null);
    }

    public final void setLogLevel(int i) {
        logLevel = i;
    }

    public final void setObserver(LoggerObserver observer2) {
        observer2.getClass();
        observer.set(observer2);
    }

    public void v(e6y tag, k1l msg, Throwable tr) {
        msg.getClass();
        log(2, tag != null ? tag.a : null, msg.a, tr, new C03071(tag, msg, tr));
    }

    @Override // defpackage.bhj
    public void w(e6y tag, k1l msg, Throwable tr) {
        msg.getClass();
        log(5, tag != null ? tag.a : null, msg.a, tr, new C03081(tag, msg, tr));
    }

    /* JADX INFO: renamed from: com.mapbox.common.logger.MapboxLogger$d$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function0<Unit> {
        final /* synthetic */ k1l $msg;
        final /* synthetic */ e6y $tag;
        final /* synthetic */ Throwable $tr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e6y e6yVar, k1l k1lVar, Throwable th) {
            super(0);
            this.$tag = e6yVar;
            this.$msg = k1lVar;
            this.$tr = th;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m330invoke() {
            String str;
            e6y e6yVar = this.$tag;
            if (e6yVar == null || (str = e6yVar.a) == null) {
                str = MapboxLogger.DEFAULT_TAG;
            }
            Log.d(str, this.$msg.a, this.$tr);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m330invoke();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.common.logger.MapboxLogger$e$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03051 extends unh implements Function0<Unit> {
        final /* synthetic */ k1l $msg;
        final /* synthetic */ e6y $tag;
        final /* synthetic */ Throwable $tr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03051(e6y e6yVar, k1l k1lVar, Throwable th) {
            super(0);
            this.$tag = e6yVar;
            this.$msg = k1lVar;
            this.$tr = th;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m331invoke() {
            String str;
            e6y e6yVar = this.$tag;
            if (e6yVar == null || (str = e6yVar.a) == null) {
                str = MapboxLogger.DEFAULT_TAG;
            }
            Log.e(str, this.$msg.a, this.$tr);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m331invoke();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.common.logger.MapboxLogger$i$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03061 extends unh implements Function0<Unit> {
        final /* synthetic */ k1l $msg;
        final /* synthetic */ e6y $tag;
        final /* synthetic */ Throwable $tr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03061(e6y e6yVar, k1l k1lVar, Throwable th) {
            super(0);
            this.$tag = e6yVar;
            this.$msg = k1lVar;
            this.$tr = th;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m332invoke() {
            String str;
            e6y e6yVar = this.$tag;
            if (e6yVar == null || (str = e6yVar.a) == null) {
                str = MapboxLogger.DEFAULT_TAG;
            }
            Log.i(str, this.$msg.a, this.$tr);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m332invoke();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.common.logger.MapboxLogger$v$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03071 extends unh implements Function0<Unit> {
        final /* synthetic */ k1l $msg;
        final /* synthetic */ e6y $tag;
        final /* synthetic */ Throwable $tr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03071(e6y e6yVar, k1l k1lVar, Throwable th) {
            super(0);
            this.$tag = e6yVar;
            this.$msg = k1lVar;
            this.$tr = th;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m333invoke() {
            String str;
            e6y e6yVar = this.$tag;
            if (e6yVar == null || (str = e6yVar.a) == null) {
                str = MapboxLogger.DEFAULT_TAG;
            }
            Log.v(str, this.$msg.a, this.$tr);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m333invoke();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.common.logger.MapboxLogger$w$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03081 extends unh implements Function0<Unit> {
        final /* synthetic */ k1l $msg;
        final /* synthetic */ e6y $tag;
        final /* synthetic */ Throwable $tr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03081(e6y e6yVar, k1l k1lVar, Throwable th) {
            super(0);
            this.$tag = e6yVar;
            this.$msg = k1lVar;
            this.$tr = th;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m334invoke() {
            String str;
            e6y e6yVar = this.$tag;
            if (e6yVar == null || (str = e6yVar.a) == null) {
                str = MapboxLogger.DEFAULT_TAG;
            }
            Log.w(str, this.$msg.a, this.$tr);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m334invoke();
            return Unit.a;
        }
    }

    public static /* synthetic */ void getLogLevel$annotations() {
    }

    public final void d(k1l msg) {
        msg.getClass();
        d(null, msg, null);
    }

    public final void e(k1l msg) {
        msg.getClass();
        e(null, msg, null);
    }

    public final void i(k1l msg) {
        msg.getClass();
        i(null, msg, null);
    }

    public final void v(k1l msg) {
        msg.getClass();
        v(null, msg, null);
    }

    public final void w(k1l msg) {
        msg.getClass();
        w(null, msg, null);
    }

    public final void d(k1l msg, Throwable tr) {
        msg.getClass();
        tr.getClass();
        d(null, msg, tr);
    }

    public final void e(k1l msg, Throwable tr) {
        msg.getClass();
        tr.getClass();
        e(null, msg, tr);
    }

    public final void i(k1l msg, Throwable tr) {
        msg.getClass();
        tr.getClass();
        i(null, msg, tr);
    }

    public final void v(k1l msg, Throwable tr) {
        msg.getClass();
        tr.getClass();
        v(null, msg, tr);
    }

    public final void w(k1l msg, Throwable tr) {
        msg.getClass();
        tr.getClass();
        w(null, msg, tr);
    }

    public final void d(e6y tag, k1l msg) {
        tag.getClass();
        msg.getClass();
        d(tag, msg, null);
    }

    public final void e(e6y tag, k1l msg) {
        tag.getClass();
        msg.getClass();
        e(tag, msg, null);
    }

    public final void i(e6y tag, k1l msg) {
        tag.getClass();
        msg.getClass();
        i(tag, msg, null);
    }

    public final void v(e6y tag, k1l msg) {
        tag.getClass();
        msg.getClass();
        v(tag, msg, null);
    }

    public final void w(e6y tag, k1l msg) {
        tag.getClass();
        msg.getClass();
        w(tag, msg, null);
    }
}
