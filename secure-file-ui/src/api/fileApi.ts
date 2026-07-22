import axios from "axios";
import type {StoredFile} from "../types/StoredFile";

const API_URL = "http://localhost:8080/api/files";

export const uploadFile = async (
    file: File
): Promise<StoredFile> => {

    const formData = new FormData();

    formData.append("file", file);

    const response = await axios.post<StoredFile>(
        API_URL,
        formData
    );

    return response.data;
};

export const downloadFile = async (
    id: string,
    fileName: string
) => {

    const response = await axios.get(
        `${API_URL}/${id}/download`,
        {
            responseType: "blob"
        }
    );

    const url = window.URL.createObjectURL(
        new Blob([response.data])
    );

    const link = document.createElement("a");
    link.href = url;

    link.setAttribute(
        "download",
        fileName
    );

    document.body.appendChild(link);

    link.click();

    link.remove();

    window.URL.revokeObjectURL(url);
};

export const getFiles = async (): Promise<StoredFile[]> => {

    const response = await axios.get<StoredFile[]>(
        API_URL
    );

    return response.data;
};