package com.google.firebase.perf.session.gauges;

import android.content.Context;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.util.Timer;
import defpackage.aq1;
import defpackage.ar00;
import defpackage.au5;
import defpackage.b71;
import defpackage.bu5;
import defpackage.er5;
import defpackage.f71;
import defpackage.h1;
import defpackage.kp6;
import defpackage.mge;
import defpackage.myk;
import defpackage.np6;
import defpackage.oge;
import defpackage.pge;
import defpackage.pny;
import defpackage.qge;
import defpackage.rax;
import defpackage.sge;
import defpackage.tge;
import defpackage.vtx;
import defpackage.ws5;
import defpackage.xt5;
import defpackage.yao;
import defpackage.yt5;
import defpackage.yvh;
import defpackage.zg5;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private aq1 applicationProcessState;
    private final ws5 configResolver;
    private final yvh cpuGaugeCollector;
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final yvh gaugeManagerExecutor;
    private qge gaugeMetadataManager;
    private final yvh memoryGaugeCollector;
    private String sessionId;
    private final ar00 transportManager;
    private static final b71 logger = b71.d();
    private static final GaugeManager instance = new GaugeManager();

    private GaugeManager() {
        this(new yvh(new zg5((byte) 6)), ar00.t, ws5.e(), null, new yvh(new zg5((byte) 7)), new yvh(new zg5((byte) 8)));
    }

    private long getCpuGaugeCollectionFrequencyMs(aq1 aq1Var) {
        long jLongValue;
        int i = mge.a[aq1Var.ordinal()];
        if (i == 1) {
            ws5 ws5Var = this.configResolver;
            ws5Var.getClass();
            xt5 xt5VarK0 = xt5.k0();
            yao yaoVarJ = ws5Var.j(xt5VarK0);
            if (yaoVarJ.b() && ws5.n(((Long) yaoVarJ.a()).longValue())) {
                jLongValue = ((Long) yaoVarJ.a()).longValue();
            } else {
                yao yaoVar = ws5Var.a.getLong("fpr_session_gauge_cpu_capture_frequency_bg_ms");
                if (yaoVar.b() && ws5.n(((Long) yaoVar.a()).longValue())) {
                    ws5Var.c.e(((Long) yaoVar.a()).longValue(), "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs");
                    jLongValue = ((Long) yaoVar.a()).longValue();
                } else {
                    yao yaoVarC = ws5Var.c(xt5VarK0);
                    jLongValue = (yaoVarC.b() && ws5.n(((Long) yaoVarC.a()).longValue())) ? ((Long) yaoVarC.a()).longValue() : 0L;
                }
            }
        } else if (i != 2) {
            jLongValue = -1;
        } else {
            ws5 ws5Var2 = this.configResolver;
            RemoteConfigManager remoteConfigManager = ws5Var2.a;
            yt5 yt5VarK0 = yt5.k0();
            yao yaoVarJ2 = ws5Var2.j(yt5VarK0);
            if (yaoVarJ2.b() && ws5.n(((Long) yaoVarJ2.a()).longValue())) {
                jLongValue = ((Long) yaoVarJ2.a()).longValue();
            } else {
                yao yaoVar2 = remoteConfigManager.getLong("fpr_session_gauge_cpu_capture_frequency_fg_ms");
                if (yaoVar2.b() && ws5.n(((Long) yaoVar2.a()).longValue())) {
                    ws5Var2.c.e(((Long) yaoVar2.a()).longValue(), "com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs");
                    jLongValue = ((Long) yaoVar2.a()).longValue();
                } else {
                    yao yaoVarC2 = ws5Var2.c(yt5VarK0);
                    if (yaoVarC2.b() && ws5.n(((Long) yaoVarC2.a()).longValue())) {
                        jLongValue = ((Long) yaoVarC2.a()).longValue();
                    } else {
                        jLongValue = remoteConfigManager.isLastFetchFailed() ? 300L : 100L;
                    }
                }
            }
        }
        if (kp6.b(jLongValue)) {
            return -1L;
        }
        return jLongValue;
    }

    private pge getGaugeMetadata() {
        oge ogeVarY = pge.y();
        qge qgeVar = this.gaugeMetadataManager;
        rax raxVar = rax.BYTES;
        ogeVarY.o(pny.d(raxVar.toKilobytes(qgeVar.c.totalMem)));
        ogeVarY.p(pny.d(raxVar.toKilobytes(this.gaugeMetadataManager.a.maxMemory())));
        ogeVarY.q(pny.d(rax.MEGABYTES.toKilobytes(this.gaugeMetadataManager.b.getMemoryClass())));
        return (pge) ogeVarY.i();
    }

    public static synchronized GaugeManager getInstance() {
        return instance;
    }

    private long getMemoryGaugeCollectionFrequencyMs(aq1 aq1Var) {
        long jLongValue;
        int i = mge.a[aq1Var.ordinal()];
        if (i == 1) {
            ws5 ws5Var = this.configResolver;
            ws5Var.getClass();
            au5 au5VarK0 = au5.k0();
            yao yaoVarJ = ws5Var.j(au5VarK0);
            if (yaoVarJ.b() && ws5.n(((Long) yaoVarJ.a()).longValue())) {
                jLongValue = ((Long) yaoVarJ.a()).longValue();
            } else {
                yao yaoVar = ws5Var.a.getLong("fpr_session_gauge_memory_capture_frequency_bg_ms");
                if (yaoVar.b() && ws5.n(((Long) yaoVar.a()).longValue())) {
                    ws5Var.c.e(((Long) yaoVar.a()).longValue(), "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs");
                    jLongValue = ((Long) yaoVar.a()).longValue();
                } else {
                    yao yaoVarC = ws5Var.c(au5VarK0);
                    jLongValue = (yaoVarC.b() && ws5.n(((Long) yaoVarC.a()).longValue())) ? ((Long) yaoVarC.a()).longValue() : 0L;
                }
            }
        } else if (i != 2) {
            jLongValue = -1;
        } else {
            ws5 ws5Var2 = this.configResolver;
            RemoteConfigManager remoteConfigManager = ws5Var2.a;
            bu5 bu5VarK0 = bu5.k0();
            yao yaoVarJ2 = ws5Var2.j(bu5VarK0);
            if (yaoVarJ2.b() && ws5.n(((Long) yaoVarJ2.a()).longValue())) {
                jLongValue = ((Long) yaoVarJ2.a()).longValue();
            } else {
                yao yaoVar2 = remoteConfigManager.getLong("fpr_session_gauge_memory_capture_frequency_fg_ms");
                if (yaoVar2.b() && ws5.n(((Long) yaoVar2.a()).longValue())) {
                    ws5Var2.c.e(((Long) yaoVar2.a()).longValue(), "com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs");
                    jLongValue = ((Long) yaoVar2.a()).longValue();
                } else {
                    yao yaoVarC2 = ws5Var2.c(bu5VarK0);
                    if (yaoVarC2.b() && ws5.n(((Long) yaoVarC2.a()).longValue())) {
                        jLongValue = ((Long) yaoVarC2.a()).longValue();
                    } else {
                        jLongValue = remoteConfigManager.isLastFetchFailed() ? 300L : 100L;
                    }
                }
            }
        }
        if (myk.b(jLongValue)) {
            return -1L;
        }
        return jLongValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ kp6 lambda$new$0() {
        return new kp6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ myk lambda$new$1() {
        return new myk();
    }

    private boolean startCollectingCpuMetrics(long j, Timer timer) {
        if (j == -1) {
            logger.a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        ((kp6) this.cpuGaugeCollector.get()).d(j, timer);
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j, Timer timer) {
        if (j == -1) {
            logger.a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        ((myk) this.memoryGaugeCollector.get()).d(j, timer);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: syncFlush, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$stopCollectingGauges$3(String str, aq1 aq1Var) {
        sge sgeVarF = tge.F();
        while (!((kp6) this.cpuGaugeCollector.get()).a.isEmpty()) {
            sgeVarF.p((np6) ((kp6) this.cpuGaugeCollector.get()).a.poll());
        }
        while (!((myk) this.memoryGaugeCollector.get()).b.isEmpty()) {
            sgeVarF.o((f71) ((myk) this.memoryGaugeCollector.get()).b.poll());
        }
        sgeVarF.r(str);
        ar00 ar00Var = this.transportManager;
        ar00Var.j.execute(new vtx(ar00Var, (tge) sgeVarF.i(), aq1Var, (byte) 2));
    }

    public void collectGaugeMetricOnce(Timer timer) {
        collectGaugeMetricOnce((kp6) this.cpuGaugeCollector.get(), (myk) this.memoryGaugeCollector.get(), timer);
    }

    public void initializeGaugeMetadataManager(Context context) {
        this.gaugeMetadataManager = new qge(context);
    }

    public boolean logGaugeMetadata(String str, aq1 aq1Var) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        sge sgeVarF = tge.F();
        sgeVarF.r(str);
        sgeVarF.q(getGaugeMetadata());
        tge tgeVar = (tge) sgeVarF.i();
        ar00 ar00Var = this.transportManager;
        ar00Var.j.execute(new vtx(ar00Var, tgeVar, aq1Var, (byte) 2));
        return true;
    }

    public void startCollectingGauges(PerfSession perfSession, aq1 aq1Var) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(aq1Var, perfSession.c);
        if (jStartCollectingGauges == -1) {
            logger.f("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        String str = perfSession.b;
        this.sessionId = str;
        this.applicationProcessState = aq1Var;
        try {
            long j = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).scheduleAtFixedRate(new h1(this, str, aq1Var, (byte) 18), j, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            logger.f("Unable to start collecting Gauges: " + e.getMessage());
        }
    }

    public void stopCollectingGauges() {
        String str = this.sessionId;
        if (str == null) {
            return;
        }
        aq1 aq1Var = this.applicationProcessState;
        ((kp6) this.cpuGaugeCollector.get()).e();
        ((myk) this.memoryGaugeCollector.get()).e();
        ScheduledFuture scheduledFuture = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).schedule(new er5(this, str, aq1Var, (byte) 4), 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = aq1.APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    private static void collectGaugeMetricOnce(kp6 kp6Var, myk mykVar, Timer timer) {
        kp6Var.a(timer);
        mykVar.a(timer);
    }

    public GaugeManager(yvh yvhVar, ar00 ar00Var, ws5 ws5Var, qge qgeVar, yvh yvhVar2, yvh yvhVar3) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = aq1.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.gaugeManagerExecutor = yvhVar;
        this.transportManager = ar00Var;
        this.configResolver = ws5Var;
        this.gaugeMetadataManager = qgeVar;
        this.cpuGaugeCollector = yvhVar2;
        this.memoryGaugeCollector = yvhVar3;
    }

    private long startCollectingGauges(aq1 aq1Var, Timer timer) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(aq1Var);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, timer)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(aq1Var);
        if (startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, timer)) {
            return cpuGaugeCollectionFrequencyMs == -1 ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs);
        }
        return cpuGaugeCollectionFrequencyMs;
    }
}
