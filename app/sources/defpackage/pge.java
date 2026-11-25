package defpackage;

import com.google.protobuf.d;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pge extends d implements s1l {
    public static final int CPU_CLOCK_RATE_KHZ_FIELD_NUMBER = 2;
    public static final int CPU_PROCESSOR_COUNT_FIELD_NUMBER = 6;
    private static final pge DEFAULT_INSTANCE;
    public static final int DEVICE_RAM_SIZE_KB_FIELD_NUMBER = 3;
    public static final int MAX_APP_JAVA_HEAP_MEMORY_KB_FIELD_NUMBER = 4;
    public static final int MAX_ENCOURAGED_APP_JAVA_HEAP_MEMORY_KB_FIELD_NUMBER = 5;
    private static volatile epp PARSER = null;
    public static final int PROCESS_NAME_FIELD_NUMBER = 1;
    private int bitField0_;
    private int cpuClockRateKhz_;
    private int cpuProcessorCount_;
    private int deviceRamSizeKb_;
    private int maxAppJavaHeapMemoryKb_;
    private int maxEncouragedAppJavaHeapMemoryKb_;
    private String processName_ = "";

    static {
        pge pgeVar = new pge();
        DEFAULT_INSTANCE = pgeVar;
        d.s(pge.class, pgeVar);
    }

    public static pge w() {
        return DEFAULT_INSTANCE;
    }

    public static oge y() {
        return (oge) DEFAULT_INSTANCE.j();
    }

    public final void A(int i) {
        this.bitField0_ |= 16;
        this.maxAppJavaHeapMemoryKb_ = i;
    }

    public final void B(int i) {
        this.bitField0_ |= 32;
        this.maxEncouragedAppJavaHeapMemoryKb_ = i;
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (nge.a[wheVar.ordinal()]) {
            case 1:
                return new pge();
            case 2:
                return new oge(DEFAULT_INSTANCE);
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0003\u0004င\u0004\u0005င\u0005\u0006င\u0002", new Object[]{"bitField0_", "processName_", "cpuClockRateKhz_", "deviceRamSizeKb_", "maxAppJavaHeapMemoryKb_", "maxEncouragedAppJavaHeapMemoryKb_", "cpuProcessorCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (pge.class) {
                    try {
                        pheVar = PARSER;
                        if (pheVar == null) {
                            pheVar = new phe(DEFAULT_INSTANCE);
                            PARSER = pheVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return pheVar;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    public final boolean x() {
        return (this.bitField0_ & 16) != 0;
    }

    public final void z(int i) {
        this.bitField0_ |= 8;
        this.deviceRamSizeKb_ = i;
    }
}
