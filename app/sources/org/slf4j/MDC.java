package org.slf4j;

import defpackage.k530;
import java.io.Closeable;
import java.util.Deque;
import java.util.Map;
import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.helpers.Reporter;
import org.slf4j.helpers.SubstituteServiceProvider;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class MDC {
    static MDCAdapter MDC_ADAPTER = null;
    private static final String MDC_ADAPTER_CANNOT_BE_NULL_MESSAGE = "MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA";
    static final String NO_STATIC_MDC_BINDER_URL = "http://www.slf4j.org/codes.html#no_static_mdc_binder";
    static final String NULL_MDCA_URL = "http://www.slf4j.org/codes.html#null_MDCA";

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes6.dex */
    public static class MDCCloseable implements Closeable {
        private final String key;

        private MDCCloseable(String str) {
            this.key = str;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            MDC.remove(this.key);
        }
    }

    private MDC() {
    }

    public static void clear() {
        mdcAdapterNullCheck();
        getMDCAdapter().clear();
    }

    private static void emitTemporaryMDCAdapterWarningIfNeeded(SLF4JServiceProvider sLF4JServiceProvider) {
        if (sLF4JServiceProvider instanceof SubstituteServiceProvider) {
            Reporter.info("Temporary mdcAdapter given by SubstituteServiceProvider.");
            Reporter.info("This mdcAdapter will be replaced after backend initialization has completed.");
        }
    }

    public static String get(String str) throws IllegalArgumentException {
        if (str != null) {
            mdcAdapterNullCheck();
            return getMDCAdapter().get(str);
        }
        k530.l("key parameter cannot be null");
        return null;
    }

    public static Map<String, String> getCopyOfContextMap() {
        mdcAdapterNullCheck();
        return getMDCAdapter().getCopyOfContextMap();
    }

    public static MDCAdapter getMDCAdapter() {
        MDCAdapter mDCAdapter = MDC_ADAPTER;
        if (mDCAdapter != null) {
            return mDCAdapter;
        }
        MDCAdapter mDCAdapterGivenByProvider = getMDCAdapterGivenByProvider();
        MDC_ADAPTER = mDCAdapterGivenByProvider;
        return mDCAdapterGivenByProvider;
    }

    private static MDCAdapter getMDCAdapterGivenByProvider() {
        SLF4JServiceProvider provider = LoggerFactory.getProvider();
        if (provider != null) {
            MDCAdapter mDCAdapter = provider.getMDCAdapter();
            emitTemporaryMDCAdapterWarningIfNeeded(provider);
            return mDCAdapter;
        }
        Reporter.error("Failed to find provider.");
        Reporter.error("Defaulting to no-operation MDCAdapter implementation.");
        return new NOPMDCAdapter();
    }

    private static void mdcAdapterNullCheck() {
        if (getMDCAdapter() != null) {
            return;
        }
        k530.f(MDC_ADAPTER_CANNOT_BE_NULL_MESSAGE);
    }

    public static String popByKey(String str) {
        mdcAdapterNullCheck();
        return getMDCAdapter().popByKey(str);
    }

    public static void pushByKey(String str, String str2) {
        mdcAdapterNullCheck();
        getMDCAdapter().pushByKey(str, str2);
    }

    public static void put(String str, String str2) throws IllegalArgumentException {
        if (str == null) {
            k530.l("key parameter cannot be null");
        } else if (getMDCAdapter() != null) {
            getMDCAdapter().put(str, str2);
        } else {
            k530.f(MDC_ADAPTER_CANNOT_BE_NULL_MESSAGE);
        }
    }

    public static MDCCloseable putCloseable(String str, String str2) throws IllegalArgumentException {
        put(str, str2);
        return new MDCCloseable(str);
    }

    public static void remove(String str) throws IllegalArgumentException {
        if (str == null) {
            k530.l("key parameter cannot be null");
        } else {
            mdcAdapterNullCheck();
            getMDCAdapter().remove(str);
        }
    }

    public static void setContextMap(Map<String, String> map) {
        mdcAdapterNullCheck();
        getMDCAdapter().setContextMap(map);
    }

    public static void setMDCAdapter(MDCAdapter mDCAdapter) {
        if (mDCAdapter != null) {
            MDC_ADAPTER = mDCAdapter;
        } else {
            k530.f(MDC_ADAPTER_CANNOT_BE_NULL_MESSAGE);
        }
    }

    public Deque<String> getCopyOfDequeByKey(String str) {
        mdcAdapterNullCheck();
        return getMDCAdapter().getCopyOfDequeByKey(str);
    }
}
