package ch.qos.logback.classic.spi;

import defpackage.k530;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class StackTraceElementProxy implements Serializable {
    private static final long serialVersionUID = -2374374378980555982L;
    private ClassPackagingData cpd;
    final StackTraceElement ste;
    private transient String steAsString;

    public StackTraceElementProxy(StackTraceElement stackTraceElement) {
        if (stackTraceElement != null) {
            this.ste = stackTraceElement;
        } else {
            k530.l("ste cannot be null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StackTraceElementProxy stackTraceElementProxy = (StackTraceElementProxy) obj;
        if (!this.ste.equals(stackTraceElementProxy.ste)) {
            return false;
        }
        ClassPackagingData classPackagingData = this.cpd;
        ClassPackagingData classPackagingData2 = stackTraceElementProxy.cpd;
        if (classPackagingData == null) {
            if (classPackagingData2 != null) {
                return false;
            }
        } else if (!classPackagingData.equals(classPackagingData2)) {
            return false;
        }
        return true;
    }

    public ClassPackagingData getClassPackagingData() {
        return this.cpd;
    }

    public String getSTEAsString() {
        String str = this.steAsString;
        if (str != null) {
            return str;
        }
        String str2 = "at " + this.ste.toString();
        this.steAsString = str2;
        return str2;
    }

    public int hashCode() {
        return this.ste.hashCode();
    }

    public void setClassPackagingData(ClassPackagingData classPackagingData) {
        if (this.cpd == null) {
            this.cpd = classPackagingData;
        } else {
            k530.f("Packaging data has been already set");
        }
    }

    public String toString() {
        return getSTEAsString();
    }
}
