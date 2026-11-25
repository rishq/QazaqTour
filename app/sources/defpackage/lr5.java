package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.typesafe.config.ConfigException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class lr5 {
    public static volatile ccw a;

    static {
        char c;
        ecw ecwVar = qr5.a;
        HashMap map = new HashMap(System.getenv());
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            if (str.startsWith("CONFIG_FORCE_")) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.substring(13, str.length()).toCharArray();
                int length = charArray.length;
                int i = 0;
                int i2 = 0;
                while (true) {
                    char c2 = CoreConstants.DASH_CHAR;
                    if (i >= length) {
                        if (i2 > 0 && i2 < 4) {
                            if (i2 == 1) {
                                c = CoreConstants.DOT;
                            } else if (i2 != 2) {
                                c = i2 != 3 ? (char) 0 : '_';
                            } else {
                                c = '-';
                            }
                            sb.append(c);
                        } else if (i2 > 3) {
                            throw new ConfigException.BadPath(str);
                        }
                        map2.put(sb.toString(), map.get(str));
                        break;
                    }
                    char c3 = charArray[i];
                    if (c3 == '_') {
                        i2++;
                    } else {
                        if (i2 > 0 && i2 < 4) {
                            if (i2 == 1) {
                                c2 = CoreConstants.DOT;
                            } else if (i2 != 2) {
                                c2 = i2 != 3 ? (char) 0 : '_';
                            }
                            sb.append(c2);
                        } else if (i2 > 3) {
                            throw new ConfigException.BadPath(str);
                        }
                        sb.append(c3);
                        i2 = 0;
                    }
                    i++;
                }
            }
        }
        a = zjr.a(ecw.f("env variables overrides"), map2.entrySet());
    }
}
