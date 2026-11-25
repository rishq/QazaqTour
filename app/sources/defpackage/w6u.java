package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class w6u implements Serializable {
    private long localId;
    private String name;
    private String uid;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class a {
        public static final w6u LOOP = new w6u(0, "L", "Loop");
        public static final w6u OUT_AND_BACK = new w6u(0, "O", "Out & Back");
        public static final w6u POINT_TO_POINT = new w6u(0, "P", "Point to Point");
        public static final w6u POINT_TO_POINT_M = new w6u(0, "M", "Multiple Points");
    }

    public w6u(long j, String str, String str2) {
        this.localId = j;
        this.uid = str;
        this.name = str2;
    }

    public static w6u valueOf(String str) {
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 76:
                if (str.equals("L")) {
                    b = 0;
                }
                break;
            case 77:
                if (str.equals("M")) {
                    b = 1;
                }
                break;
            case 79:
                if (str.equals("O")) {
                    b = 2;
                }
                break;
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                if (str.equals("P")) {
                    b = 3;
                }
                break;
        }
        switch (b) {
            case 0:
                return a.LOOP;
            case 1:
                return a.POINT_TO_POINT_M;
            case 2:
                return a.OUT_AND_BACK;
            case 3:
                return a.POINT_TO_POINT;
            default:
                return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof w6u)) {
            return false;
        }
        w6u w6uVar = (w6u) obj;
        String str = this.uid;
        String str2 = w6uVar.uid;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        if (this.localId != w6uVar.localId) {
            return false;
        }
        String str3 = this.name;
        String str4 = w6uVar.name;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        return true;
    }

    public long getLocalId() {
        return this.localId;
    }

    public String getName() {
        return this.name;
    }

    public String getUid() {
        return this.uid;
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.localId;
        int i = (((iHashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.name;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RouteType [localId=");
        sb.append(this.localId);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", name=");
        return u.p(sb, this.name, "]");
    }

    public w6u() {
    }
}
