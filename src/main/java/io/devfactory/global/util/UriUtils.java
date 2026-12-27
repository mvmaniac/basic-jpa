package io.devfactory.global.util;

import java.net.URI;

import lombok.experimental.UtilityClass;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@UtilityClass
public class UriUtils {

  public static URI buildUriToRetrieveById(Long retrieveId) {
    return ServletUriComponentsBuilder
        .fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(retrieveId)
        .toUri();
  }

}
