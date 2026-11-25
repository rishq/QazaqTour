package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class as30 implements fs30 {
    public static final int[] d = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final m330 e = new m330(new kmu((byte) 11));
    public static final m330 f = new m330(new onu((byte) 11));
    public g260 b;
    public final wku c = new wku((byte) 12);

    public final void a(int i, ArrayList arrayList) {
        wku wkuVar = this.c;
        switch (i) {
            case 0:
                arrayList.add(new yw30((byte) 1));
                break;
            case 1:
                arrayList.add(new yw30((byte) 2));
                break;
            case 2:
                arrayList.add(new xy30());
                break;
            case 3:
                arrayList.add(new ys30());
                break;
            case 4:
                cs30 cs30VarP = e.p(0);
                if (cs30VarP == null) {
                    arrayList.add(new st30());
                } else {
                    arrayList.add(cs30VarP);
                }
                break;
            case 5:
                arrayList.add(new ut30());
                break;
            case 6:
                arrayList.add(new nv30(new lm8((byte) 1), 0, wkuVar));
                break;
            case 7:
                arrayList.add(new qv30());
                break;
            case 8:
                m160 m160Var = o160.c;
                arrayList.add(new hw30(wkuVar, 0, g260.f));
                arrayList.add(new jw30(wkuVar, 0));
                break;
            case 9:
                arrayList.add(new yw30((byte) 0));
                break;
            case 10:
                arrayList.add(new mz30());
                break;
            case 11:
                if (this.b == null) {
                    m160 m160Var2 = o160.c;
                    this.b = g260.f;
                }
                arrayList.add(new pz30(wkuVar, new uh50(), new ptr(this.b)));
                break;
            case 12:
                vz30 vz30Var = new vz30();
                vz30Var.c = 0;
                vz30Var.d = -1L;
                vz30Var.f = -1;
                vz30Var.g = -1L;
                arrayList.add(vz30Var);
                break;
            case 14:
                arrayList.add(new qt30((byte) 2));
                break;
            case 15:
                cs30 cs30VarP2 = f.p(new Object[0]);
                if (cs30VarP2 != null) {
                    arrayList.add(cs30VarP2);
                }
                break;
            case 16:
                arrayList.add(new it30(wkuVar));
                break;
            case 17:
                arrayList.add(new qt30((byte) 1));
                break;
            case 18:
                arrayList.add(new pt30((byte) 2));
                break;
            case 19:
                arrayList.add(new qt30((byte) 0));
                break;
            case 20:
                arrayList.add(new pt30((byte) 1));
                break;
            case 21:
                arrayList.add(new pt30((byte) 0));
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d7 A[PHI: r18
  0x01d7: PHI (r18v2 int) = (r18v0 int), (r18v1 int), (r18v1 int) binds: [B:125:0x01d5, B:128:0x01e3, B:131:0x01ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x004b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.fs30
    public final synchronized cs30[] e(Uri uri, Map map) {
        ArrayList arrayList;
        int i;
        try {
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            String str = null;
            if (list != null && !list.isEmpty()) {
                str = (String) list.get(0);
            }
            int i2 = 6;
            int i3 = 1;
            if (str != null) {
                String strE = x540.e(str);
                switch (strE.hashCode()) {
                    case -2123537834:
                        if (strE.equals("audio/eac3-joc")) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1662384011:
                        if (strE.equals("video/mp2p")) {
                            i = 10;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1662384007:
                        if (strE.equals("video/mp2t")) {
                            i = 11;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1662095187:
                        if (strE.equals("video/webm")) {
                            i = 6;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1606874997:
                        if (strE.equals("audio/amr-wb")) {
                            i = 3;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1487656890:
                        if (strE.equals("image/avif")) {
                            i = 21;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1487464693:
                        if (strE.equals("image/heic")) {
                            i = 20;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1487464690:
                        if (strE.equals("image/heif")) {
                            i = 20;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1487394660:
                        if (strE.equals("image/jpeg")) {
                            i = 14;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1487018032:
                        if (strE.equals("image/webp")) {
                            i = 18;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1248337486:
                        if (strE.equals("application/mp4")) {
                            i = 8;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1079884372:
                        if (strE.equals("video/x-msvideo")) {
                            i = 16;
                        } else {
                            i = -1;
                        }
                        break;
                    case -1004728940:
                        if (strE.equals("text/vtt")) {
                            i = 13;
                        } else {
                            i = -1;
                        }
                        break;
                    case -879272239:
                        if (strE.equals("image/bmp")) {
                            i = 19;
                        } else {
                            i = -1;
                        }
                        break;
                    case -879258763:
                        if (strE.equals("image/png")) {
                            i = 17;
                        } else {
                            i = -1;
                        }
                        break;
                    case -387023398:
                        if (strE.equals("audio/x-matroska")) {
                            i = 6;
                        } else {
                            i = -1;
                        }
                        break;
                    case -43467528:
                        if (strE.equals("application/webm")) {
                            i = 6;
                        } else {
                            i = -1;
                        }
                        break;
                    case 13915911:
                        if (strE.equals("video/x-flv")) {
                            i = 5;
                        } else {
                            i = -1;
                        }
                        break;
                    case 187078296:
                        if (strE.equals("audio/ac3")) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        break;
                    case 187078297:
                        if (strE.equals("audio/ac4")) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        break;
                    case 187078669:
                        if (strE.equals("audio/amr")) {
                            i = 3;
                        } else {
                            i = -1;
                        }
                        break;
                    case 187090232:
                        if (strE.equals("audio/mp4")) {
                            i = 8;
                        } else {
                            i = -1;
                        }
                        break;
                    case 187091926:
                        if (strE.equals("audio/ogg")) {
                            i = 9;
                        } else {
                            i = -1;
                        }
                        break;
                    case 187099443:
                        if (strE.equals("audio/wav")) {
                            i = 12;
                        } else {
                            i = -1;
                        }
                        break;
                    case 1331848029:
                        if (strE.equals("video/mp4")) {
                            i = 8;
                        } else {
                            i = -1;
                        }
                        break;
                    case 1503095341:
                        if (strE.equals("audio/3gpp")) {
                            i = 3;
                        } else {
                            i = -1;
                        }
                        break;
                    case 1504578661:
                        if (strE.equals("audio/eac3")) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        break;
                    case 1504619009:
                        if (strE.equals("audio/flac")) {
                            i = 4;
                        } else {
                            i = -1;
                        }
                        break;
                    case 1504824762:
                        if (strE.equals("audio/midi")) {
                            i = 15;
                        } else {
                            i = -1;
                        }
                        break;
                    case 1504831518:
                        if (strE.equals("audio/mpeg")) {
                            i = 7;
                        } else {
                            i = -1;
                        }
                        break;
                    case 1505118770:
                        if (strE.equals("audio/webm")) {
                            i = 6;
                        } else {
                            i = -1;
                        }
                        break;
                    case 2039520277:
                        if (strE.equals("video/x-matroska")) {
                            i = 6;
                        } else {
                            i = -1;
                        }
                        break;
                    default:
                        i = -1;
                        break;
                }
            } else {
                i = -1;
            }
            if (i != -1) {
                a(i, arrayList);
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                i2 = -1;
            } else if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
                i2 = 0;
            } else if (lastPathSegment.endsWith(".ac4")) {
                i2 = i3;
            } else {
                i3 = 2;
                if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
                    i2 = i3;
                } else if (lastPathSegment.endsWith(".amr")) {
                    i2 = 3;
                } else if (lastPathSegment.endsWith(".flac")) {
                    i2 = 4;
                } else if (lastPathSegment.endsWith(".flv")) {
                    i2 = 5;
                } else if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
                    i2 = 15;
                } else if (!lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) && !lastPathSegment.endsWith(".webm")) {
                    if (lastPathSegment.endsWith(".mp3")) {
                        i2 = 7;
                    } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                        i2 = 8;
                    } else if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
                        i2 = 9;
                    } else if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
                        i2 = 10;
                    } else if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
                        i2 = 11;
                    } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
                        i2 = 12;
                    } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
                        i2 = 13;
                    } else if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
                        i2 = 14;
                    } else if (lastPathSegment.endsWith(".avi")) {
                        i2 = 16;
                    } else if (lastPathSegment.endsWith(".png")) {
                        i2 = 17;
                    } else if (lastPathSegment.endsWith(".webp")) {
                        i2 = 18;
                    } else if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
                        i2 = 19;
                    } else if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
                        i2 = 20;
                    } else if (lastPathSegment.endsWith(".avif")) {
                        i2 = 21;
                    } else {
                        i2 = -1;
                    }
                }
            }
            if (i2 != -1 && i2 != i) {
                a(i2, arrayList);
            }
            int[] iArr = d;
            for (int i4 = 0; i4 < 21; i4++) {
                int i5 = iArr[i4];
                if (i5 != i && i5 != i2) {
                    a(i5, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (cs30[]) arrayList.toArray(new cs30[arrayList.size()]);
    }
}
