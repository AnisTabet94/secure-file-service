import { useEffect, useState } from "react";
import type {StoredFile} from "../types/StoredFile";
import { downloadFile, getFiles } from "../api/fileApi";
import "./FileList.css";

interface Props {
    refresh: number;
}

function FileList({ refresh }: Props) {

    const [files, setFiles] = useState<StoredFile[]>([]);

    useEffect(() => {
        loadFiles();
    }, [refresh]);

    const loadFiles = async () => {
        const result = await getFiles();
        setFiles(result);
    };

    return (

        <div>
            <h2>
                Fichiers chargés
            </h2>

            <table className="file-table">
                <thead>
                <tr>
                    <th>Nom du fichier</th>
                    <th>Date de création</th>
                    <th>Taille</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
                </thead>

                <tbody>

                {
                    files.map(file => (
                        <tr key={file.id}>

                            <td>
                                {file.fileName}
                            </td>

                            <td>
                                {new Date(file.createdAt).toLocaleDateString("fr-FR")}
                            </td>

                            <td>
                                {file.size} octets
                            </td>

                            <td
                                className={
                                    file.status === "CLEAN"
                                        ? "status-clean"
                                        : file.status === "INFECTED"
                                            ? "status-infected"
                                            : "status-pending"
                                }
                            >
                                {file.status}
                            </td>

                            <td>

                                <button
                                    disabled={
                                        file.status !== "CLEAN"
                                    }

                                    onClick={() =>
                                        downloadFile(
                                            file.id,
                                            file.fileName
                                        )
                                    }

                                >  Télécharger

                                </button>

                            </td>


                        </tr>

                    ))
                }

                </tbody>

            </table>

        </div>

    );
}


export default FileList;