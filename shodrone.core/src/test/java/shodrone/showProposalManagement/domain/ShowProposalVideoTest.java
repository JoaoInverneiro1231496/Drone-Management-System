package shodrone.showProposalManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShowProposalVideoTest {

    @Test
    void valueOfShouldCreateInstanceWithSimpleDomain() {
        ShowProposalVideo video = ShowProposalVideo.valueOf("example.com");
        assertEquals("example.com", video.toString());
    }

    @Test
    void valueOfShouldCreateInstanceWithSubdomain() {
        ShowProposalVideo video = ShowProposalVideo.valueOf("sub.example.com");
        assertEquals("sub.example.com", video.toString());
    }

    @Test
    void valueOfShouldAllowHttpUrl() {
        ShowProposalVideo video = ShowProposalVideo.valueOf("http://example.com/video");
        assertEquals("http://example.com/video", video.toString());
    }

    @Test
    void valueOfShouldAllowHttpsUrl() {
        ShowProposalVideo video = ShowProposalVideo.valueOf("https://example.com/path/to/video");
        assertEquals("https://example.com/path/to/video", video.toString());
    }

    @Test
    void valueOfShouldCreateInstanceWithComplexUrl() {
        ShowProposalVideo video = ShowProposalVideo.valueOf("https://sub.domain.example.com/path/to/video.mp4?query=param#fragment");
        assertEquals("https://sub.domain.example.com/path/to/video.mp4?query=param#fragment", video.toString());
    }

    @Test
    void valueOfShouldThrowIfNull() {
        assertThrows(IllegalArgumentException.class, () -> ShowProposalVideo.valueOf(null));
    }

    @Test
    void valueOfShouldThrowIfEmpty() {
        assertThrows(IllegalArgumentException.class, () -> ShowProposalVideo.valueOf(""));
    }

    @Test
    void valueOfShouldThrowIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> ShowProposalVideo.valueOf("invalid link with spaces"));
    }

    @Test
    void equalsShouldReturnTrueForSameLink() {
        ShowProposalVideo v1 = ShowProposalVideo.valueOf("example.com/video");
        ShowProposalVideo v2 = ShowProposalVideo.valueOf("example.com/video");
        assertEquals(v1, v2);
    }

    @Test
    void equalsShouldReturnTrueForSameObject() {
        ShowProposalVideo video = ShowProposalVideo.valueOf("example.com/video");
        assertEquals(video, video);
    }

    @Test
    void differentLinkShouldNotBeEqual() {
        ShowProposalVideo v1 = ShowProposalVideo.valueOf("example.com/video1");
        ShowProposalVideo v2 = ShowProposalVideo.valueOf("example.com/video2");
        assertNotEquals(v1, v2);
    }

    @Test
    void notEqualToOtherObjectType() {
        ShowProposalVideo video = ShowProposalVideo.valueOf("example.com/video1");
        assertNotEquals(video, new Object());
    }

    @Test
    void hashCodeShouldBeSameForSameLink() {
        ShowProposalVideo v1 = ShowProposalVideo.valueOf("example.com/video");
        ShowProposalVideo v2 = ShowProposalVideo.valueOf("example.com/video");
        assertEquals(v1.hashCode(), v2.hashCode());
    }

    @Test
    void toStringShouldReturnLink() {
        ShowProposalVideo video = ShowProposalVideo.valueOf("example.com/video");
        assertEquals("example.com/video", video.toString());
    }
}