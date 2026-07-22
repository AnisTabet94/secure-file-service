export interface StoredFile {

    id: string;

    fileName: string;

    path: string;

    size: number;

    status:
        | "PENDING_SCAN"
        | "CLEAN"
        | "INFECTED"
        | "ERROR";

    createdAt: string;
}