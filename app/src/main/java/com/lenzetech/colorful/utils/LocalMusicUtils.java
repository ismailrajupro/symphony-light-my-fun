package com.lenzetech.colorful.utils;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import com.lenzetech.colorful.entity.Song;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LocalMusicUtils {
    private static String album;
    private static final Uri albumArtUri = Uri.parse("content://media/external/audio/albumart");
    private static long albumId;
    private static int duration;
    private static long id;
    public static List<Song> list;
    private static String name;
    private static String path;
    private static String singer;
    private static long size;
    public static Song song;

    public static List<Song> getmusic(Context context) {
        list = new ArrayList();
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, null, null, "title_key");
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                song = new Song();
                name = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                id = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                singer = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("artist"));
                path = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                duration = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("duration"));
                size = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_size"));
                albumId = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("album_id"));
                album = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("album"));
                song.setSinger(singer);
                song.setPath(path);
                song.setDuration(duration);
                song.setSize(size);
                song.setId(id);
                song.setAlbumId(albumId);
                song.setAlbum(album);
                if (size > 800000) {
                    if (name.contains("-")) {
                        String[] strArrSplit = name.split("-");
                        String str = strArrSplit[0];
                        singer = str;
                        song.setSinger(str);
                        String str2 = strArrSplit[1];
                        name = str2;
                        song.setName(str2);
                    } else {
                        song.setName(name);
                    }
                    list.add(song);
                }
            }
        }
        cursorQuery.close();
        return list;
    }

    public static String formatTime(int i) {
        int i2 = i / 1000;
        int i3 = i2 % 60;
        if (i3 < 10) {
            return (i2 / 60) + ":0" + i3;
        }
        return (i2 / 60) + ":" + i3;
    }

    public static Bitmap getArtwork(Context context, long j, long j2, boolean z, boolean z2) throws Throwable {
        BitmapFactory.Options options = null;
        InputStream inputStreamOpenInputStream = null;
        Bitmap artworkFromFile;
        InputStream inputStream = null;
        if (j2 < 0) {
            if (j < 0 && (artworkFromFile = getArtworkFromFile(context, j, -1L)) != null) {
                return artworkFromFile;
            }
            if (z) {
                return getDefaultArtwork(context, z2);
            }
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriWithAppendedId = ContentUris.withAppendedId(albumArtUri, j2);
        if (uriWithAppendedId == null) {
            return null;
        }
        Throwable th = null;
        try {
            try {
                InputStream inputStreamOpenInputStream2 = contentResolver.openInputStream(uriWithAppendedId);
                try {
                    options = new BitmapFactory.Options();
                    options.inSampleSize = 1;
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
                    if (z2) {
                        options.inSampleSize = computeSampleSize(options, 40);
                    } else {
                        options.inSampleSize = computeSampleSize(options, 600);
                    }
                    options.inJustDecodeBounds = false;
                    options.inDither = false;
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    inputStreamOpenInputStream = contentResolver.openInputStream(uriWithAppendedId);
                } catch (FileNotFoundException unused) {
                    inputStream = inputStreamOpenInputStream2;
                } catch (Throwable th_inner) {
                    th = th_inner;
                    inputStream = inputStreamOpenInputStream2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception ignored) {
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return bitmapDecodeStream;
        } catch (Exception ignored) {
            inputStream = inputStreamOpenInputStream;
            Bitmap artworkFromFile2 = getArtworkFromFile(context, j, j2);
            if (artworkFromFile2 != null) {
                if (artworkFromFile2.getConfig() == null && (artworkFromFile2 = artworkFromFile2.copy(Bitmap.Config.RGB_565, false)) == null && z) {
                    Bitmap defaultArtwork = getDefaultArtwork(context, z2);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    return defaultArtwork;
                }
            } else if (z) {
                artworkFromFile2 = getDefaultArtwork(context, z2);
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            return artworkFromFile2;
        } catch (Throwable th3) {
            th = th3;
            inputStream = inputStreamOpenInputStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Bitmap getArtworkFromFile(Context context, long j, long j2) {
        FileDescriptor fileDescriptor = null;
        if (j2 < 0 && j < 0) {
            throw new IllegalArgumentException("Must specify an album or a song id");
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            if (j2 < 0) {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse("content://media/external/audio/media/" + j + "/albumart"), "r");
                fileDescriptor = parcelFileDescriptorOpenFileDescriptor != null ? parcelFileDescriptorOpenFileDescriptor.getFileDescriptor() : null;
            } else {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2 = context.getContentResolver().openFileDescriptor(ContentUris.withAppendedId(albumArtUri, j2), "r");
                if (parcelFileDescriptorOpenFileDescriptor2 != null) {
                    fileDescriptor = parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor();
                }
            }
            options.inSampleSize = 1;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
            options.inSampleSize = 100;
            options.inJustDecodeBounds = false;
            options.inDither = false;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Bitmap getDefaultArtwork(Context context, boolean z) {
        new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.RGB_565;
        return null;
    }

    public static int computeSampleSize(BitmapFactory.Options options, int i) {
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        int iMax = Math.max(i2 / i, i3 / i);
        if (iMax == 0) {
            return 1;
        }
        if (iMax > 1 && i2 > i && i2 / iMax < i) {
            iMax--;
        }
        return (iMax <= 1 || i3 <= i || i3 / iMax >= i) ? iMax : iMax - 1;
    }

    public static String getAlbumArt(Context context, long j) {
        String string;
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://media/external/audio/albums/" + Long.toString(j)), new String[]{"album_art"}, null, null, null);
        if (cursorQuery.getCount() <= 0 || cursorQuery.getColumnCount() <= 0) {
            string = null;
        } else {
            cursorQuery.moveToNext();
            string = cursorQuery.getString(0);
        }
        cursorQuery.close();
        if (string != null) {
            return string;
        }
        return null;
    }
}
