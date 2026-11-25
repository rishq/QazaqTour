package defpackage;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class i1i {
    public final /* synthetic */ byte a;
    public final Object b;
    public Object c;
    public volatile Object d;

    public i1i(Class cls, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new ph40();
                this.c = cls.getName();
                break;
            case 3:
                this.b = new ph40();
                this.c = cls.getName();
                break;
            default:
                this.b = new Object();
                this.c = cls.getName();
                break;
        }
    }

    public void a() {
        vij vijVarBuild = (vij) this.d;
        if (vijVarBuild == null) {
            synchronized (this.b) {
                try {
                    vijVarBuild = (vij) this.d;
                    if (vijVarBuild == null) {
                        d3l d3lVarBuild = (d3l) this.c;
                        if (d3lVarBuild == null) {
                            d3lVarBuild = rp8.b().a("io.opentelemetry.sdk.logs").build();
                            this.c = d3lVarBuild;
                        }
                        vijVarBuild = d3lVarBuild.b("otel.sdk.log.created").k("{log_record}").h("The number of logs submitted to enabled SDK Loggers.").build();
                        this.d = vijVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        vijVarBuild.g();
    }

    public Logger b() {
        Logger logger = (Logger) this.d;
        if (logger != null) {
            return logger;
        }
        synchronized (this.b) {
            try {
                Logger logger2 = (Logger) this.d;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger((String) this.c);
                this.d = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Logger c() {
        Logger logger;
        Logger logger2;
        Logger logger3;
        switch (this.a) {
            case 2:
                Logger logger4 = (Logger) this.d;
                if (logger4 != null) {
                    return logger4;
                }
                synchronized (((ph40) this.b)) {
                    try {
                        logger = (Logger) this.d;
                        if (logger == null) {
                            logger = Logger.getLogger((String) this.c);
                            this.d = logger;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return logger;
            case 3:
                Logger logger5 = (Logger) this.d;
                if (logger5 != null) {
                    return logger5;
                }
                synchronized (((ph40) this.b)) {
                    try {
                        logger2 = (Logger) this.d;
                        if (logger2 == null) {
                            logger2 = Logger.getLogger((String) this.c);
                            this.d = logger2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return logger2;
            default:
                Logger logger6 = (Logger) this.d;
                if (logger6 != null) {
                    return logger6;
                }
                synchronized (((ph40) this.b)) {
                    try {
                        logger3 = (Logger) this.d;
                        if (logger3 == null) {
                            logger3 = Logger.getLogger((String) this.c);
                            this.d = logger3;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return logger3;
        }
    }

    public i1i(d1v d1vVar) {
        this.a = (byte) 1;
        this.b = new Object();
    }

    public i1i() {
        this.a = (byte) 4;
        this.b = new ph40();
        this.c = sq40.class.getName();
    }
}
