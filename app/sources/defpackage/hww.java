package defpackage;

import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import android.os.Build;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hww {
    public static final cqs a = sfg.z(12);

    public static sfg a(AudioDeviceInfo audioDeviceInfo) {
        List<AudioProfile> audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(new wc2((byte) 0)).reversed());
        Iterator<AudioProfile> it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile audioProfileF = gww.f(it.next());
            if (audioProfileF.getEncapsulationType() != 1 && va20.M(audioProfileF.getFormat())) {
                for (int i : audioProfileF.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i));
                }
            }
        }
        return sfg.u(treeSet);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0181  */
    /* JADX WARN: Code duplicated, block: B:130:0x019e A[RETURN] */
    public static sfg b(AudioDeviceInfo audioDeviceInfo) {
        int type;
        sfg sfgVarA;
        sfg sfgVarU;
        int speakerLayoutChannelMask;
        boolean zG = fos.G(audioDeviceInfo.getType());
        cqs cqsVar = a;
        if (!zG) {
            if (audioDeviceInfo.getType() == 1) {
                return sfg.z(4);
            }
            if (audioDeviceInfo.getType() == 2) {
                if (Build.VERSION.SDK_INT >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
                    return sfg.z(Integer.valueOf(speakerLayoutChannelMask));
                }
                sm30.I("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                return cqsVar;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 31 && audioDeviceInfo.getType() == 10) {
                sfg sfgVarA2 = a(audioDeviceInfo);
                if (!sfgVarA2.isEmpty()) {
                    return sfgVarA2;
                }
                sfg sfgVarG = t41.g(audioDeviceInfo.getAudioDescriptors());
                if (!sfgVarG.isEmpty()) {
                    return sfgVarG;
                }
            } else if (i >= 31) {
                int type2 = audioDeviceInfo.getType();
                if (i >= 31 && type2 == 29) {
                    sfg sfgVarA3 = a(audioDeviceInfo);
                    if (!sfgVarA3.isEmpty()) {
                        return sfgVarA3;
                    }
                    List audioDescriptors = audioDeviceInfo.getAudioDescriptors();
                    if (i >= 34) {
                        if (i < 34 || audioDescriptors == null) {
                            ofg ofgVar = sfg.c;
                            sfgVarU = cqs.f;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = audioDescriptors.iterator();
                            while (it.hasNext()) {
                                AudioDescriptor audioDescriptorE = r82.e(it.next());
                                if (audioDescriptorE.getStandard() == 2) {
                                    byte[] descriptor = audioDescriptorE.getDescriptor();
                                    if (descriptor.length != 3) {
                                        sm30.I("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
                                    } else {
                                        int i2 = 0;
                                        if (Build.VERSION.SDK_INT >= 34 && descriptor.length == 3) {
                                            byte b = descriptor[0];
                                            i2 = (b & 1) != 0 ? 12 : 0;
                                            if ((b & 2) != 0) {
                                                i2 |= 32;
                                            }
                                            if ((b & 4) != 0) {
                                                i2 |= 16;
                                            }
                                            if ((b & 8) != 0) {
                                                i2 |= 192;
                                            }
                                            if ((b & 16) != 0) {
                                                i2 |= 1024;
                                            }
                                            if ((b & HttpConstants.SP) != 0) {
                                                i2 |= 768;
                                            }
                                            if ((b & 128) != 0) {
                                                i2 |= 201326592;
                                            }
                                            byte b2 = descriptor[1];
                                            if ((b2 & 1) != 0) {
                                                i2 |= 81920;
                                            }
                                            if ((b2 & 2) != 0) {
                                                i2 |= 8192;
                                            }
                                            if ((b2 & 4) != 0) {
                                                i2 |= 32768;
                                            }
                                            if ((b2 & 8) != 0) {
                                                i2 |= 6144;
                                            }
                                            if ((b2 & 16) != 0) {
                                                i2 |= 33554432;
                                            }
                                            if ((b2 & HttpConstants.SP) != 0) {
                                                i2 |= 262144;
                                            }
                                            if ((b2 & 64) != 0) {
                                                i2 |= 6144;
                                            }
                                            if ((b2 & 128) != 0) {
                                                i2 |= 3145728;
                                            }
                                            byte b3 = descriptor[2];
                                            if ((b3 & 1) != 0) {
                                                i2 |= 655360;
                                            }
                                            if ((b3 & 2) != 0) {
                                                i2 = 8388608 | i2;
                                            }
                                            if ((b3 & 4) != 0) {
                                                i2 |= 20971520;
                                            }
                                        }
                                        arrayList.add(Integer.valueOf(i2));
                                    }
                                }
                            }
                            arrayList.sort(new p((byte) 2));
                            sfgVarU = sfg.u(arrayList);
                        }
                        if (!sfgVarU.isEmpty()) {
                            return sfgVarU;
                        }
                    }
                    sfg sfgVarG2 = t41.g(audioDescriptors);
                    if (!sfgVarG2.isEmpty()) {
                        return sfgVarG2;
                    }
                } else if (i >= 31 && ((type = audioDeviceInfo.getType()) == 11 || type == 12 || (i >= 31 && type == 22))) {
                    sfgVarA = a(audioDeviceInfo);
                    if (!sfgVarA.isEmpty()) {
                        return sfgVarA;
                    }
                }
            } else if (i >= 31) {
                sfgVarA = a(audioDeviceInfo);
                if (!sfgVarA.isEmpty()) {
                    return sfgVarA;
                }
            }
        }
        return cqsVar;
    }
}
