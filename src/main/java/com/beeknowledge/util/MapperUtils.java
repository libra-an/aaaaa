package com.beeknowledge.util;
import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration;
import org.modelmapper.convention.MatchingStrategies;

public class MapperUtils {
    private static final ModelMapper modelMapper = new ModelMapper();

    static {
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setFieldMatchingEnabled(true)
                .setFieldAccessLevel(Configuration.AccessLevel.PRIVATE)
                // Hỗ trợ record trong phiên bản mới
                .setImplicitMappingEnabled(true)
                .setSkipNullEnabled(true);  // Thêm tùy chọn này để xử lý null values
    }

    public static <S, D> D map(S source, Class<D> destinationType) {
        return modelMapper.map(source, destinationType);
    }

    public static <S, T> void mapToExisting(S source, T target) {
        modelMapper.map(source, target);
    }

    public static ModelMapper getModelMapper() {
        return modelMapper;
    }
}